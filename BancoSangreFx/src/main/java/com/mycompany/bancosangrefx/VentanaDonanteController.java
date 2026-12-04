package com.mycompany.bancosangrefx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import poo.Donante;
import poo.GestionBanco;

public class VentanaDonanteController implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtEdad;
    @FXML
    private TextField txtTipoSanguineo;
    @FXML
    private ComboBox<String> cmbSexo;
    @FXML
    private TextField txtPeso;
    @FXML
    private TextField txtAltura;
    @FXML
    private Button btnRegistrar;
    @FXML
    private TableView<Donante> tblDonantes;
    @FXML
    private TableColumn<Donante, String> colNombre;
    @FXML
    private TableColumn<Donante, Integer> colEdad;
    @FXML
    private TableColumn<Donante, Double> colPeso;
    @FXML
    private TableColumn<Donante, Double> colAltura;
    @FXML
    private TableColumn<Donante, String> colTipoSanguineo;
    @FXML
    private TableColumn<Donante, String> colSexo;

    private GestionBanco gestionBanco;
    private int siguienteId = 1;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cmbSexo.getItems().addAll("Femenino", "Masculino");

        // Ajusta d.obtenerNombre() si en Persona el método tiene otro nombre (por ejemplo d.getNombre())
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerNombre()));
        colEdad.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().obtenerEdad()).asObject());
        colPeso.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().obtenerPeso()).asObject());
        colAltura.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().obtenerAltura()).asObject());
        colSexo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerSexo()));

       colTipoSanguineo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerTipoSang()));
    }

    public void setGestionBanco(GestionBanco gestionBanco) {
        this.gestionBanco = gestionBanco;
    }

    @FXML
    private void botonRegistrar(ActionEvent event) {
        if (gestionBanco == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión", "No se ha asignado la instancia de GestionBanco.");
            return;
        }

        String nombre = txtNombre.getText().trim();
        String tipoSang = txtTipoSanguineo.getText().trim();
        String sexo = cmbSexo.getValue();

        if (nombre.isEmpty() || tipoSang.isEmpty() || sexo == null
                || txtEdad.getText().isBlank() || txtPeso.getText().isBlank() || txtAltura.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Completa todos los campos antes de registrar.");
            return;
        }

        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            String ultimaDonacion = "Sin registro previo";

            Donante nuevoDonante = new Donante(sexo, siguienteId, nombre, edad, peso,
               altura,tipoSang,  ultimaDonacion );

            boolean registrado = gestionBanco.registrarDonante(nuevoDonante);
            if (registrado) {
                siguienteId++;
                tblDonantes.getItems().add(nuevoDonante);
                limpiarCampos();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Registro exitoso", "Donante registrado correctamente.");
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "No registrado", "No se pudo registrar (capacidad llena o donante nulo).");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Formato inválido", "Edad debe ser entero; peso y altura deben ser numéricos.");
        }
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        txtAltura.clear();
        txtTipoSanguineo.clear();
        cmbSexo.setValue(null);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}