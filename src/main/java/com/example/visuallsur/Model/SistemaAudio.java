package com.example.visuallsur.Model;

public class SistemaAudio extends ArriendoEquipo{
    private int canales;
    private String conexion;

    public SistemaAudio(String codigo, String descripcion, String fechaRegistro, int dias, String estado, Cliente cliente, int canales, String conexion) {
        super(codigo, descripcion, fechaRegistro, dias, estado, cliente);
        setCanales(canales);
        setConexion(conexion);
    }

    public int getCanales() {
        return canales;
    }

    public void setCanales(int canales) {
        if (canales < 2 || canales > 16){
            throw new IllegalArgumentException("los canales deben estar entre 2 y 16");
        }
        this.canales = canales;
    }

    public String getConexion() {
        return conexion;
    }

    public void setConexion(String conexion) {
        if (conexion == null || !(conexion.equals("Alambrica")||conexion.equals("Inalambrica"))){
            throw new IllegalArgumentException("La conexion debe ser Alambrica o Inalambrica");
        }
        this.conexion = conexion;
    }

    @Override
    public String getTipo(){
        return "Sistema de Audio";
    }



    @Override
    public double calcularValor(){
        return 8000 * getDias() + 1500 * getDias() * canales;
    }
}
