package com.example.visuallsur.Dao;

import com.example.visuallsur.DataBase.DatabaseConnection;
import com.example.visuallsur.Model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArriendoDaoImpl implements ArriendoDao {

    @Override
    public void insertar(ArriendoEquipo arriendo) throws PersistenciaException {
        try (Connection con = DatabaseConnection.getConnection()) {

            if (arriendo instanceof Camara) {
                Camara cam = (Camara) arriendo;
                String sql = "INSERT INTO arriendo(codigo_arriendo, descripcion, fecRegistro, dias, estado, resolucion, sensor, seguro, id_tipo, id_cliente) VALUES (?,?,?,?,?,?,?,?,?,(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?))";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, cam.getCodigo());
                ps.setString(2, cam.getDescripcion());
                ps.setString(3, cam.getFechaRegistro());
                ps.setInt(4, cam.getDias());
                ps.setString(5, cam.getEstado());
                ps.setInt(6, cam.getResolucion());
                ps.setString(7, cam.getSensor());
                ps.setBoolean(8, cam.isSeguro());
                ps.setInt(9, 1);
                ps.setString(10, cam.getCliente().getCodigo());
                ps.executeUpdate();
            }
            else if (arriendo instanceof SistemaAudio) {
                SistemaAudio audio = (SistemaAudio) arriendo;
                String sql = "INSERT INTO arriendo(codigo_arriendo, descripcion, fecRegistro, dias, estado, canales, conexion, id_tipo, id_cliente) VALUES (?,?,?,?,?,?,?,?,(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?))";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, audio.getCodigo());
                ps.setString(2, audio.getDescripcion());
                ps.setString(3, audio.getFechaRegistro());
                ps.setInt(4, audio.getDias());
                ps.setString(5, audio.getEstado());
                ps.setInt(6, audio.getCanales());
                ps.setString(7, audio.getConexion());
                ps.setInt(8, 2);
                ps.setString(9, audio.getCliente().getCodigo());
                ps.executeUpdate();
            }
            else if (arriendo instanceof Iluminacion) {
                Iluminacion ilu = (Iluminacion) arriendo;
                String sql = "INSERT INTO arriendo(codigo_arriendo, descripcion, fecRegistro, dias, estado, cantFocos, tipoLuz, id_tipo, id_cliente) VALUES (?,?,?,?,?,?,?,?,(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?))";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, ilu.getCodigo());
                ps.setString(2, ilu.getDescripcion());
                ps.setString(3, ilu.getFechaRegistro());
                ps.setInt(4, ilu.getDias());
                ps.setString(5, ilu.getEstado());
                ps.setInt(6, ilu.getCantidadFocos());
                ps.setString(7, ilu.getTipoLuz());
                ps.setInt(8, 3);
                ps.setString(9, ilu.getCliente().getCodigo());
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar el arriendo: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(ArriendoEquipo arriendo) throws PersistenciaException {
        try (Connection con = DatabaseConnection.getConnection()) {

            if (arriendo instanceof Camara) {
                Camara cam = (Camara) arriendo;
                String sql = "UPDATE arriendo SET descripcion=?, fecRegistro=?, dias=?, estado=?, resolucion=?, sensor=?, seguro=?, canales=NULL, conexion=NULL, cantFocos=NULL, tipoLuz=NULL, id_tipo=1, id_cliente=(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?) WHERE codigo_arriendo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, cam.getDescripcion());
                ps.setString(2, cam.getFechaRegistro());
                ps.setInt(3, cam.getDias());
                ps.setString(4, cam.getEstado());
                ps.setInt(5, cam.getResolucion());
                ps.setString(6, cam.getSensor());
                ps.setBoolean(7, cam.isSeguro());
                ps.setString(8, cam.getCliente().getCodigo());
                ps.setString(9, cam.getCodigo());
                ps.executeUpdate();
            }
            else if (arriendo instanceof SistemaAudio) {
                SistemaAudio audio = (SistemaAudio) arriendo;
                String sql = "UPDATE arriendo SET descripcion=?, fecRegistro=?, dias=?, estado=?, canales=?, conexion=?, resolucion=NULL, sensor=NULL, seguro=NULL, cantFocos=NULL, tipoLuz=NULL, id_tipo=2, id_cliente=(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?) WHERE codigo_arriendo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, audio.getDescripcion());
                ps.setString(2, audio.getFechaRegistro());
                ps.setInt(3, audio.getDias());
                ps.setString(4, audio.getEstado());
                ps.setInt(5, audio.getCanales());
                ps.setString(6, audio.getConexion());
                ps.setString(7, audio.getCliente().getCodigo());
                ps.setString(8, audio.getCodigo());
                ps.executeUpdate();
            }
            else if (arriendo instanceof Iluminacion) {
                Iluminacion ilu = (Iluminacion) arriendo;
                String sql = "UPDATE arriendo SET descripcion=?, fecRegistro=?, dias=?, estado=?, cantFocos=?, tipoLuz=?, resolucion=NULL, sensor=NULL, seguro=NULL, canales=NULL, conexion=NULL, id_tipo=3, id_cliente=(SELECT id_cliente FROM cliente WHERE codigo_cliente = ?) WHERE codigo_arriendo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, ilu.getDescripcion());
                ps.setString(2, ilu.getFechaRegistro());
                ps.setInt(3, ilu.getDias());
                ps.setString(4, ilu.getEstado());
                ps.setInt(5, ilu.getCantidadFocos());
                ps.setString(6, ilu.getTipoLuz());
                ps.setString(7, ilu.getCliente().getCodigo());
                ps.setString(8, ilu.getCodigo());
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el arriendo: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM arriendo WHERE codigo_arriendo = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el arriendo: " + e.getMessage(), e);
        }
    }

    @Override
    public List<ArriendoEquipo> listar() throws PersistenciaException {
        List<ArriendoEquipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM arriendo a JOIN cliente c ON a.id_cliente = c.id_cliente";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getInt("id_cliente"),
                        rs.getString("codigo_cliente"), rs.getString("nombre_cliente"));

                String codigo = rs.getString("codigo_arriendo");
                String descripcion = rs.getString("descripcion");
                String fecha = rs.getString("fecRegistro");
                int dias = rs.getInt("dias");
                String estado = rs.getString("estado");
                int tipo = rs.getInt("id_tipo");

                if (tipo == 1) {
                    lista.add(new Camara(codigo, descripcion, fecha, dias, estado, cliente,
                            rs.getInt("resolucion"), rs.getString("sensor"), rs.getBoolean("seguro")));
                } else if (tipo == 2) {
                    lista.add(new SistemaAudio(codigo, descripcion, fecha, dias, estado, cliente,
                            rs.getInt("canales"), rs.getString("conexion")));
                } else if (tipo == 3) {
                    lista.add(new Iluminacion(codigo, descripcion, fecha, dias, estado, cliente,
                            rs.getInt("cantFocos"), rs.getString("tipoLuz")));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar arriendos: " + e.getMessage(), e);
        }
        return lista;
    }
}
