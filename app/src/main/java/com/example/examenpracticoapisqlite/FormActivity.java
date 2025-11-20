package com.example.examenpracticoapisqlite;

import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.StrictMode;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FormActivity extends AppCompatActivity {

    EditText edtEmpresaNombre, edtEmpresaTelefono, edtEmpresaDomicilio, edtEmpresaObservacion, edtEmpresaContacto, edtEmpresaAbreviatura;
    Button btnGuardarEmpresa;
    RecyclerView rvEmpresa;
    DbHelper db;
    EmpresaAdapter adapter;
    ArrayList<Empresa> listaEmpresas;
    String apiUrl = "http://apijobs.somee.com/api/Empresas";
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        edtEmpresaNombre = findViewById(R.id.edtEmpresaNombre);
        edtEmpresaTelefono = findViewById(R.id.edtEmpresaTelefono);
        edtEmpresaDomicilio = findViewById(R.id.edtEmpresaDomicilio);
        edtEmpresaContacto = findViewById(R.id.edtEmpresaContacto);
        edtEmpresaObservacion = findViewById(R.id.edtEmpresaObservaciones);
        edtEmpresaAbreviatura = findViewById(R.id.edtEmpresaAbreviatura);
        btnGuardarEmpresa = findViewById(R.id.btnGuardarEmpresa);
        rvEmpresa = findViewById(R.id.rvEmpresas);

        rvEmpresa.setLayoutManager(new LinearLayoutManager(this));
        executorService = Executors.newSingleThreadExecutor();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        db = new DbHelper(this);

        listaEmpresas = new ArrayList<>();

        cargarDesdeApi();

        btnGuardarEmpresa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtEmpresaNombre.getText().toString().trim();
                String telefono = edtEmpresaTelefono.getText().toString().trim();
                String domicilio = edtEmpresaDomicilio.getText().toString().trim();
                String observaciones = edtEmpresaObservacion.getText().toString().trim();
                String contacto = edtEmpresaContacto.getText().toString().trim();
                String abreviatura = edtEmpresaAbreviatura.getText().toString().trim();

                if(nombre.isEmpty()){
                    Toast.makeText(FormActivity.this ,"El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean exito = db.insertarEmpresa(nombre, telefono, domicilio, observaciones, contacto, abreviatura);

                if(exito){
                    Toast.makeText(FormActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    edtEmpresaNombre.setText("");
                    edtEmpresaTelefono.setText("");
                    edtEmpresaDomicilio.setText("");
                    edtEmpresaObservacion.setText("");
                    edtEmpresaContacto.setText("");
                    edtEmpresaAbreviatura.setText("");
                    cargarRoles();
                }else{
                    Toast.makeText(FormActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        executorService.execute(() -> {
            boolean cargaDesdeApi = cargarDesdeApi();

            if (!cargaDesdeApi) {
                runOnUiThread(() -> cargarEmpresasSql());
            }
        });
    }

    private void cargarEmpresasSql() {
        listaEmpresas = db.obtenerEmpresas();
        adapter = new EmpresaAdapter(this, listaEmpresas);
        rvEmpresa.setAdapter(adapter);
        Toast.makeText(this, "Datos cargados desde SQLite (sin conexión)", Toast.LENGTH_SHORT).show();
    }

    private boolean cargarDesdeApi() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setConnectTimeout(5000);
            con.setReadTimeout(5000);

            int responseCode = con.getResponseCode();

            if (responseCode != HttpURLConnection.HTTP_OK) {
                return false;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONArray array = new JSONArray(respuesta.toString());
            ArrayList<Empresa> tempList = new ArrayList<>();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                Empresa e = new Empresa();
                e.setIdEmpresa(obj.optInt("IdEmpresa", 0));
                e.setNombre(obj.optString("Nombre", "sin nombre"));
                e.setTelefonos(obj.optString("Telefonos", "sin telefono"));
                e.setDomicilio(obj.optString("Domicilio", "sin domicilio"));
                e.setObservaciones(obj.optString("Observaciones", "sin observaciones"));
                e.setContacto(obj.optString("Contacto", "sin contacto"));
                e.setAbreviatura(obj.optString("Abreviatura", "sin abreviatura"));

                tempList.add(e);
            }

            runOnUiThread(() -> {
                listaEmpresas.clear();
                listaEmpresas.addAll(tempList);
                adapter = new EmpresaAdapter(this, listaEmpresas);
                rvEmpresa.setAdapter(adapter);
                Toast.makeText(this, "Datos cargados desde API", Toast.LENGTH_SHORT).show();
            });

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}