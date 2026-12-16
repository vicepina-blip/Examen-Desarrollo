package com.example.visuallsur.Model;

public class Camara extends ArriendoEquipo {
    private int resolucion;
    private String sensor;
    private boolean seguro;

    public Camara(String codigo, String descripcion, String fechaRegistro, int dias, String estado, Cliente cliente, int resolucion, String sensor, boolean seguro) {
        super(codigo, descripcion, fechaRegistro, dias, estado, cliente);
       setResolucion(resolucion);
       setSensor(sensor);
       setSeguro(seguro);
    }

    public int getResolucion() {
        return resolucion;
    }

    public void setResolucion(int resolucion) {
        this.resolucion = resolucion;
    }

    public String getSensor() {
        return sensor;
    }

    public void setSensor(String sensor) {
        this.sensor = sensor;
    }

    public boolean isSeguro() {
        return seguro;
    }

    public void setSeguro(boolean seguro) {
        this.seguro = seguro;
    }

    @Override
    public double calcularValor(){
        double valor = 12000 * getDias();
        if (seguro){
            valor = valor + 2000 *getDias();
        }
        return valor;
    }
}
