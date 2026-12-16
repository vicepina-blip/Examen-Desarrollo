package com.example.visuallsur.Model;

public class Cliente {
    private int id;
    private String codigo;
    private String nombre;

    public Cliente(int id, String codigo, String nombre) {
        this.id = id;
        setCodigo(codigo);
        setNombre(nombre);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty() ){
            throw new IllegalArgumentException("El Codigo Del Cliente es Obligatorio");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del cliente Es obligatorio");

        }
        this.nombre = nombre.trim();
    }

}
