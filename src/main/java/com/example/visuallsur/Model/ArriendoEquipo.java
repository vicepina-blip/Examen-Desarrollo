package com.example.visuallsur.Model;

public abstract class ArriendoEquipo implements IValorizable {
    private String codigo;
    private String descripcion;
    private String fechaRegistro;
    private int dias;
    private String estado;
    private Cliente cliente;

    public ArriendoEquipo(String codigo,String descripcion, String fechaRegistro,int dias,String estado,Cliente cliente){
        setCodigo(codigo);
        setDescripcion(descripcion);
        setFechaRegistro(fechaRegistro);
        setDias(dias);
        setEstado(estado);
        setCliente(cliente);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("El codigo es Obligatorio");
        }
        this.codigo = codigo.trim();
    }// NO SE HACER LA OTRA VALIDACION...

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()){
            throw new IllegalArgumentException("La descripcion es obligatoria");
        }
        this.descripcion = descripcion.trim();
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        if(fechaRegistro == null || fechaRegistro.trim().isEmpty()){
            throw new IllegalArgumentException("la fecha de registro es obligatoria");
        }
        this.fechaRegistro = fechaRegistro.trim();
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        if (dias < 1 || dias > 30){
            throw new IllegalArgumentException("Los dias de arriendo deben estar entre 1 a 30");
        }
        this.dias = dias;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !(estado.equals("Registrado")|| estado.equals("en Proceso")
                || estado.equals("Listo")|| estado.equals("Cerrado"))){
            throw new IllegalArgumentException("El estado debe ser Registrado, en Proceso, Listo, Cerrado");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null){
            throw new IllegalArgumentException("Debe seleccionar y/o Registrar un cliente");
        }
        this.cliente = cliente;
    }

    public double getValor(){
        return calcularValor();
    }

    public String getNombreCliente(){
        return cliente.getNombre();
    }

    public abstract String getTipo();
}
