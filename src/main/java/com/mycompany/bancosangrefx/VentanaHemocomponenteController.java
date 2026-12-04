package com.mycompany.bancosangrefx;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import poo.ConcentradoEritrocitario;
import poo.GestionBanco;
import poo.Hemocomponente;

public class VentanaHemocomponenteController implements Initializable {

    private GestionBanco gestionBanco;

    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtTipoSang;
    @FXML
    private TextField txtVolumen;
    @FXML
    private DatePicker dateFechaExt;
    @FXML
    private TextField txtIdDonante;
    @FXML
    private TextField txtHb;
    @FXML
    private TextField txtHto;
    @FXML
    private Button btnRegistrarunidad;

    @FXML
    private TextField txtSoloCodigo;
    @FXML
    private Button btnBuscarUnidad;
    @FXML
    private TableView<FilaUnidad> tblUnidades;
    @FXML
    private TableColumn<FilaUnidad, String> colCodigo;
    @FXML
    private TableColumn<FilaUnidad, String> colTipo;

    private final ObservableList<FilaUnidad> filasUnidades = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cmbTipo.getItems().setAll("Concentrado Eritrocitario", "Concentrado Plaquetario",
        "Plasma Fresco Congelado", "Pull Concentrado Plaq");

        colCodigo.setCellValueFactory(cell -> cell.getValue().codigoProperty());
        colTipo.setCellValueFactory(cell -> cell.getValue().tipoProperty());
        tblUnidades.setItems(filasUnidades);
    }

    public void setGestionBanco(GestionBanco gestionBanco) {
        this.gestionBanco = gestionBanco;
    }


    @FXML
    private void registrarunidad(ActionEvent event) {
        if (gestionBanco == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se ha inicializado GestionBanco.");
            return;
        }

        String tipoSeleccionado = cmbTipo.getValue();
        String codigo = txtCodigo.getText().trim();
        String tipoSang = txtTipoSang.getText().trim();
        LocalDate fecha = dateFechaExt.getValue();

        if (tipoSeleccionado == null || tipoSeleccionado.isBlank() || codigo.isEmpty() || tipoSang.isEmpty() || fecha == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Completa Tipo, Codigo, Tipo Sanguineo, Volumen y Fecha de extraccion.");
            return;
        }

        try {
            double volumen = Double.parseDouble(txtVolumen.getText().trim());
            int idDonante = Integer.parseInt(txtIdDonante.getText().trim());
            double hto = Double.parseDouble(txtHto.getText().trim());
            double hb = Double.parseDouble(txtHb.getText().trim());

            Hemocomponente unidad;
            if ("Concentrado Eritrocitario".equals(tipoSeleccionado)) {
                // Ajusta el orden de parametros si tu constructor de ConcentradoEritrocitario usa otro orden
                unidad = new ConcentradoEritrocitario(
                        codigo,
                        tipoSang,
                        volumen,
                        fecha.toString(),
                        idDonante,
                        hto,
                        hb
                );
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "Tipo no soportado", "Selecciona un tipo de hemocomponente valido.");
                return;
            }

            Hemocomponente[] derivados = {unidad};
            int registradas = gestionBanco.registrarFraccionamiento(derivados);
            System.out.println("Unidades registradas en cuarentena: " + registradas);

            filasUnidades.add(new FilaUnidad(codigo, tipoSeleccionado));
            limpiarCampos();
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Formato invalido", "Revisa que Volumen, Id donante, Hb y Hto sean valores numericos validos.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al registrar", ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    @FXML
    private ListView<String> lstResultadoBusqueda;

    @FXML
    private void BuscarUnidad(ActionEvent event) {
        if (gestionBanco == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se ha inicializado GestionBanco.");
            return;
        }

        String codigoBuscado = txtSoloCodigo.getText().trim();
        if (codigoBuscado.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Codigo vacio", "Ingresa un codigo para buscar.");
            return;
        }

        Hemocomponente encontrada = gestionBanco.buscarUnidad(codigoBuscado); // Ajusta al nombre real en GestionBanco
        lstResultadoBusqueda.getItems().clear();

        if (encontrada == null) {
            lstResultadoBusqueda.getItems().add("No se encontro ninguna unidad con codigo: " + codigoBuscado);
            return;
        }

        lstResultadoBusqueda.getItems().add(encontrada.obtenerResumen());
    }

    private void limpiarCampos() {
        txtCodigo.clear();
        txtTipoSang.clear();
        txtVolumen.clear();
        txtIdDonante.clear();
        txtHb.clear();
        txtHto.clear();
        dateFechaExt.setValue(null);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public static class FilaUnidad {
        private final SimpleStringProperty codigo;
        private final SimpleStringProperty tipo;

        public FilaUnidad(String codigo, String tipo) {
            this.codigo = new SimpleStringProperty(codigo);
            this.tipo = new SimpleStringProperty(tipo);
        }

        public String getCodigo() {
            return codigo.get();
        }

        public SimpleStringProperty codigoProperty() {
            return codigo;
        }

        public String getTipo() {
            return tipo.get();
        }

        public SimpleStringProperty tipoProperty() {
            return tipo;
        }
    }
}