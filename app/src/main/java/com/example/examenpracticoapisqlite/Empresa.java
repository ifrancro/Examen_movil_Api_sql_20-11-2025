package com.example.examenpracticoapisqlite;

public class Empresa {
    private int idEmpresa;
    private String Nombre;
    private String Telefonos;
    private String Domicilio;
    private String Observaciones;
    private String Contacto;
    private String Abreviatura;

    public Empresa(){

    }
    public Empresa(int idEmpresa, String nombre, String telefonos, String domicilio, String observaciones, String contacto, String abreviatura) {
        this.idEmpresa = idEmpresa;
        Nombre = nombre;
        Telefonos = telefonos;
        Domicilio = domicilio;
        Observaciones = observaciones;
        Contacto = contacto;
        Abreviatura = abreviatura;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getTelefonos() {
        return Telefonos;
    }

    public void setTelefonos(String telefonos) {
        Telefonos = telefonos;
    }

    public String getDomicilio() {
        return Domicilio;
    }

    public void setDomicilio(String domicilio) {
        Domicilio = domicilio;
    }

    public String getObservaciones() {
        return Observaciones;
    }

    public void setObservaciones(String observaciones) {
        Observaciones = observaciones;
    }

    public String getContacto() {
        return Contacto;
    }

    public void setContacto(String contacto) {
        Contacto = contacto;
    }

    public String getAbreviatura() {
        return Abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        Abreviatura = abreviatura;
    }
}
