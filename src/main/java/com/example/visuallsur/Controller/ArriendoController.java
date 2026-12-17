package com.example.visuallsur.Controller;

import com.example.visuallsur.Model.ArriendoEquipo;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ArriendoController {
    @FXML private TextField txtCodigo, txtDescripcion, txtFecha, txtDias;
    @FXML private ComboBox<String> cmbEstado, cmbTipo;
    @FXML private ComboBox<Integer> cmbResolucion;
    @FXML private ComboBox<String> cmbSensor, cmbSeguro, cmbConexion, cmbTipoLuz;
    @FXML private TextField txtCanales, txtNumFocos;
    @FXML private TextField txtCodigoCliente, txtNombreCliente;

    @FXML private TableView<ArriendoEquipo> tblArriendos;
    @FXML private TableColumn<ArriendoEquipo, String> colCodigo, colTipo, colCliente, colEstado;
    @FXML private TableColumn<ArriendoEquipo, Integer> colDias;
    @FXML private TableColumn<ArriendoEquipo, Double> colValor;

    @FXML
    public void initialize() {
    }

    @FXML private void guardar() { }
    @FXML private void actualizar() { }
    @FXML private void eliminar() { }
    @FXML private void seleccionar() { }
    @FXML
    private void limpiar() { }
}
