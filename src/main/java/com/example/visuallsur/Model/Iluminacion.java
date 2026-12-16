package com.example.visuallsur.Model;

public class Iluminacion extends ArriendoEquipo{
    private int cantidadFocos;
    private String tipoLuz;

    public Iluminacion(String codigo, String descripcion, String fechaRegistro, int dias, String estado, Cliente cliente, int cantidadFocos, String tipoLuz) {
        super(codigo, descripcion, fechaRegistro, dias, estado, cliente);
        setCantidadFocos(cantidadFocos);
        setTipoLuz(tipoLuz);
    }

    public int getCantidadFocos() {
        return cantidadFocos;
    }

    public void setCantidadFocos(int cantidadFocos) {
        if (cantidadFocos < 1 || cantidadFocos > 10){
            throw new IllegalArgumentException("la cantidad de focos debe estar entre 1 y 10");
        }
        this.cantidadFocos = cantidadFocos;
    }

    public String getTipoLuz() {
        return tipoLuz;
    }

    public void setTipoLuz(String tipoLuz) {
        if (tipoLuz == null || !(tipoLuz.equals("LED")|| tipoLuz.equals("HALOGENA"))){
            throw new IllegalArgumentException("EL tipo de luz debe ser LED o HALOGENA");
        }
        this.tipoLuz = tipoLuz;
    }

    @Override
    public double calcularValor(){
        return 6000 * getDias() + 1000 * getDias() * cantidadFocos;
    }

    @Override
    public String getTipo(){
        return "Iluminacion";
    }
}
