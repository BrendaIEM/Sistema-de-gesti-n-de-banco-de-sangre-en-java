package com.mycompany.bancosangrefx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import poo.GestionBanco;

public class VentaGestionBancoController implements Initializable {

    private GestionBanco gestionBanco = new GestionBanco();

    public void setGestionBanco(GestionBanco gestionBanco) {
        if (gestionBanco != null) {
            this.gestionBanco = gestionBanco;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    
    @FXML
    private void abrirVentanaDonantes(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/bancosangrefx/ventanaDonante.fxml")
            );
            Parent root = loader.load();

            VentanaDonanteController controller = loader.getController();
            controller.setGestionBanco(this.gestionBanco);

            Stage stage = new Stage();
            stage.setTitle("Registro de Donantes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
     @FXML
    private void abrirVentanaPruebas(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/mycompany/bancosangrefx/ventanaPruebasCruzadas.fxml"));
            Parent root = loader.load();

            VentanaPruebasCruzadasController controller = loader.getController();
            controller.setGestionBanco(this.gestionBanco);

            Stage stage = new Stage();
            stage.setTitle("Pruebas cruzadas");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void abrirVentanaHemocomp(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/bancosangrefx/ventanaHemocomponente.fxml")
            );
            Parent root = loader.load();

            // Ajusta el nombre del controlador y su método setter si lo nombraste distinto
            VentanaHemocomponenteController controller = loader.getController();
            controller.setGestionBanco(this.gestionBanco);

            Stage stage = new Stage();
            stage.setTitle("Hemocomponentes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void abrirVentaRequisitos(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/bancosangrefx/ventanaReqIso.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Requisitos ISO");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}