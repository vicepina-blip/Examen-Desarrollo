package com.example.visuallsur.Dao;

import com.example.visuallsur.Model.ArriendoEquipo;

import java.util.List;

public interface  ArriendoDao {
    void insertar(ArriendoEquipo arriendo) throws PersistenciaException;
    void actualizar(ArriendoEquipo arriendo) throws  PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
    List<ArriendoEquipo> listar() throws  PersistenciaException;
}
