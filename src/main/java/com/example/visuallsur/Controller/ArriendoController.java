package com.example.visuallsur.Controller;

import com.example.visuallsur.Dao.*;
import com.example.visuallsur.Model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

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

    private ArriendoDao arriendoDao = new ArriendoDaoImpl();

    @FXML
    public void initialize() {
        cmbEstado.getItems().addAll("Registrado", "en Proceso", "Listo", "Cerrado");
        cmbTipo.getItems().addAll("Camara", "Sistema de Audio", "Iluminacion");
        cmbResolucion.getItems().addAll(24, 48, 100);
        cmbSensor.getItems().addAll("APS-C", "FULL FRAME");
        cmbSeguro.getItems().addAll("Si", "No");
        cmbConexion.getItems().addAll("Alambrica", "Inalambrica");
        cmbTipoLuz.getItems().addAll("LED", "HALOGENA");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colDias.setCellValueFactory(new PropertyValueFactory<>("dias"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));

        cargarTabla();
    }

    private void cargarTabla() {
        try {
            tblArriendos.setItems(FXCollections.observableArrayList(arriendoDao.listar()));
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private Cliente crearCliente() {
        return new Cliente(0, txtCodigoCliente.getText().trim(), txtNombreCliente.getText().trim());
    }

    private ArriendoEquipo crearArriendo(Cliente cliente) {
        String codigo = txtCodigo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String fecha = txtFecha.getText().trim();
        int dias = Integer.parseInt(txtDias.getText().trim());
        String estado = cmbEstado.getValue();
        String tipo = cmbTipo.getValue();

        if (tipo == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo");
        }
        if (tipo.equals("Camara")) {
            if (cmbResolucion.getValue() == null) {
                throw new IllegalArgumentException("Debe seleccionar la resolucion");
            }
            boolean seguro = "Si".equals(cmbSeguro.getValue());
            return new Camara(codigo, descripcion, fecha, dias, estado, cliente,
                    cmbResolucion.getValue(), cmbSensor.getValue(), seguro);
        } else if (tipo.equals("Sistema de Audio")) {
            int canales = Integer.parseInt(txtCanales.getText().trim());
            return new SistemaAudio(codigo, descripcion, fecha, dias, estado, cliente,
                    canales, cmbConexion.getValue());
        } else {
            int focos = Integer.parseInt(txtNumFocos.getText().trim());
            return new Iluminacion(codigo, descripcion, fecha, dias, estado, cliente,
                    focos, cmbTipoLuz.getValue());
        }
    }

    @FXML
    private void guardar() {
        try {
            Cliente cliente = crearCliente();
            ArriendoEquipo arriendo = crearArriendo(cliente);
            arriendoDao.insertar(arriendo);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Arriendo guardado. Valor: $" + arriendo.calcularValor());
            cargarTabla();
            limpiar();
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dias, canales y focos deben ser numeros");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void actualizar() {
        try {
            Cliente cliente = crearCliente();
            ArriendoEquipo arriendo = crearArriendo(cliente);
            arriendoDao.actualizar(arriendo);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Arriendo actualizado");
            cargarTabla();
            limpiar();
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dias, canales y focos deben ser numeros");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        ArriendoEquipo seleccionado = tblArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccione un arriendo de la tabla");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar el arriendo " + seleccionado.getCodigo() + "?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                arriendoDao.eliminar(seleccionado.getCodigo());
                cargarTabla();
                limpiar();
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
            }
        }
    }

    @FXML
    private void seleccionar() {
        ArriendoEquipo a = tblArriendos.getSelectionModel().getSelectedItem();
        if (a == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccione un arriendo de la tabla");
            return;
        }
        limpiar();
        txtCodigo.setText(a.getCodigo());
        txtDescripcion.setText(a.getDescripcion());
        txtFecha.setText(a.getFechaRegistro());
        txtDias.setText(String.valueOf(a.getDias()));
        cmbEstado.setValue(a.getEstado());
        txtCodigoCliente.setText(a.getCliente().getCodigo());
        txtNombreCliente.setText(a.getCliente().getNombre());

        if (a instanceof Camara) {
            Camara c = (Camara) a;
            cmbTipo.setValue("Camara");
            cmbResolucion.setValue(c.getResolucion());
            cmbSensor.setValue(c.getSensor());
            cmbSeguro.setValue(c.isSeguro() ? "Si" : "No");
        } else if (a instanceof SistemaAudio) {
            SistemaAudio s = (SistemaAudio) a;
            cmbTipo.setValue("Sistema de Audio");
            txtCanales.setText(String.valueOf(s.getCanales()));
            cmbConexion.setValue(s.getConexion());
        } else if (a instanceof Iluminacion) {
            Iluminacion i = (Iluminacion) a;
            cmbTipo.setValue("Iluminacion");
            txtNumFocos.setText(String.valueOf(i.getCantidadFocos()));
            cmbTipoLuz.setValue(i.getTipoLuz());
        }
    }

    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtDescripcion.clear();
        txtFecha.clear();
        txtDias.clear();
        txtCanales.clear();
        txtNumFocos.clear();
        txtCodigoCliente.clear();
        txtNombreCliente.clear();
        cmbEstado.setValue(null);
        cmbTipo.setValue(null);
        cmbResolucion.setValue(null);
        cmbSensor.setValue(null);
        cmbSeguro.setValue(null);
        cmbConexion.setValue(null);
        cmbTipoLuz.setValue(null);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}