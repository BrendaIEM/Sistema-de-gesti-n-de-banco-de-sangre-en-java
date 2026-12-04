package com.mycompany.bancosangrefx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import poo.GestionBanco;
import poo.PersonaLab;
import poo.PruebasCompatibilidad;

public class VentanaPruebasCruzadasController implements Initializable {

    private GestionBanco gestionBanco;

    @FXML
    private CheckBox chboxtiposang;
    @FXML
    private CheckBox cbClasifD;
    @FXML
    private CheckBox cbCinversa;
    @FXML
    private TextField txtTipoSang;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtHemocomp;
    @FXML
    private TextField txtPersonal;
    @FXML
    private TextField txtidpersonal;
    @FXML
    private TextField txtRol;
    @FXML
    private CheckBox cbAcIrr;
    @FXML
    private CheckBox cbcompmayor;
    @FXML
    private CheckBox cbCompMenor;
    @FXML
    private CheckBox cdAutotestigo;
    @FXML
    private CheckBox cbsinAglutinacion;
    @FXML
    private CheckBox cbCoombs;
    @FXML
    private CheckBox cbreqCoombs;
    @FXML
    private TextField txtMotivo;
    @FXML
    private Button btRegistrar;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inicializacion si se requiere
    }

    public void setGestionBanco(GestionBanco gestionBanco) {
        this.gestionBanco = gestionBanco;
    }

    @FXML
    private void confirmatipo(ActionEvent event) {
    }

    @FXML
    private void verifClasD(ActionEvent event) {
    }

    @FXML
    private void verifCInversa(ActionEvent event) {
    }

    @FXML
    private void verifAcIrr(ActionEvent event) {
    }

    @FXML
    private void verifCompMayor(ActionEvent event) {
    }

    @FXML
    private void verifCompMenor(ActionEvent event) {
    }

    @FXML
    private void verifAutotestigo(ActionEvent event) {
    }

    @FXML
    private void verifAglutinacion(ActionEvent event) {
    }

    @FXML
    private void verifCoombs(ActionEvent event) {
    }

    @FXML
    private void verifReqCoombs(ActionEvent event) {
    }

    @FXML
    private void registrar(ActionEvent event) {
        String tipoSang = txtTipoSang.getText().trim();
        String nombreReceptor = txtNombre.getText().trim();
        String hemocomp = txtHemocomp.getText().trim();
        String personal = txtPersonal.getText().trim();
        String rol = txtRol.getText().trim();
        int idPersonal = Integer.parseInt(txtidpersonal.getText().trim());
        if (tipoSang.isEmpty() || nombreReceptor.isEmpty() || txtId.getText().trim().isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Completa Tipo sang., Nombre e id del receptor.");
            return;
        }

        try {
            int idReceptor = Integer.parseInt(txtId.getText().trim());

            // Ajusta el constructor de PersonaLab segun tu clase
            PersonaLab tecnico = new PersonaLab(idPersonal,personal, rol);

            boolean confTipo = chboxtiposang.isSelected();
            boolean clasDirecta = cbClasifD.isSelected();
            boolean clasInversa = cbCinversa.isSelected();
            boolean acIrregulares = cbAcIrr.isSelected();
            boolean compMayor = cbcompmayor.isSelected();
            boolean compMenor = cbCompMenor.isSelected();
            boolean autotestigoNeg = cdAutotestigo.isSelected();
            boolean sinAglutinacion = cbsinAglutinacion.isSelected();
            boolean coombsNeg = cbCoombs.isSelected();
            boolean reqCoombs = cbreqCoombs.isSelected();

            String motivo = txtMotivo.getText().trim();
            boolean requiereCoombs = cbreqCoombs.isSelected();

            PruebasCompatibilidad compat = new PruebasCompatibilidad(
                coombsNeg,   motivo, requiereCoombs, tipoSang, idReceptor,nombreReceptor,
                hemocomp, tecnico, chboxtiposang.isSelected(), cbClasifD.isSelected(),
                cbCinversa.isSelected(), cbAcIrr.isSelected(),  cbcompmayor.isSelected(),
                cbCompMenor.isSelected(), cdAutotestigo.isSelected(),   cbsinAglutinacion.isSelected()
            );

            System.out.println("Prueba registrada: " + compat);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro exitoso", "Se registró correctamente");
            limpiarCampos();
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "ID invalido", "El campo id del receptor debe ser un numero entero.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void limpiarCampos() {
        txtTipoSang.clear();
        txtNombre.clear();
        txtId.clear();
        txtHemocomp.clear();
        txtPersonal.clear();
        txtRol.clear();
        txtMotivo.clear();
        chboxtiposang.setSelected(false);
        cbClasifD.setSelected(false);
        cbCinversa.setSelected(false);
        cbAcIrr.setSelected(false);
        cbcompmayor.setSelected(false);
        cbCompMenor.setSelected(false);
        cdAutotestigo.setSelected(false);
        cbsinAglutinacion.setSelected(false);
        cbCoombs.setSelected(false);
        cbreqCoombs.setSelected(false);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}