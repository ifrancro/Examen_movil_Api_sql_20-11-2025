package com.example.examenpracticoapisqlite;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EmpresaAdapter extends RecyclerView.Adapter<EmpresaAdapter.ViewHolder> {
    private Context context;
    private List<Empresa> listaEmpresas;

    public EmpresaAdapter(Context context, List<Empresa> listaEmpresas) {
        this.context = context;
        this.listaEmpresas = listaEmpresas;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.empresa_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Empresa empresa = listaEmpresas.get(position);

        holder.tvNombre.setText(empresa.getNombre());
        holder.tvTelefonos.setText(empresa.getTelefonos());
        holder.tvDomicilio.setText(empresa.getDomicilio());
        holder.tvObservaciones.setText(empresa.getObservaciones());
        holder.tvContacto.setText(empresa.getContacto());
        holder.tvAbreviatura.setText(empresa.getAbreviatura());

    }

    @Override
    public int getItemCount() {
        return listaEmpresas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTelefonos, tvDomicilio, tvObservaciones, tvContacto, tvAbreviatura;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvEmpresaNombre);
            tvTelefonos = itemView.findViewById(R.id.tvTelefono);
            tvDomicilio = itemView.findViewById(R.id.tvDomicilio);
            tvObservaciones = itemView.findViewById(R.id.tvObservaciones);
            tvContacto = itemView.findViewById(R.id.tvContacto);
            tvAbreviatura = itemView.findViewById(R.id.tvAbreviatura);
        }
    }
}
