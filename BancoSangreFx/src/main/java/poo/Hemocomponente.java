/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;
import java.time.LocalDate;

/**
 *
 * @author enrri
 */
public abstract class Hemocomponente {
    private String codigo;
    private String tipoSang; 
    private double volumen;
    private LocalDate fechaExtraccion; //verificar si hay un tipo en especifico
    private LocalDate fechaCaducidad;//calcular
    private String estado; //checar los posibles estados: Cuarentena, Disponible, Reservada, Transfundida, Descartada
    private int idDonante;
        
    public Hemocomponente(String codigo, String tipoSang,  double volumen, String fechaExtraccion,  int idDonante){
        establecerDatos(codigo,tipoSang, volumen, fechaExtraccion, idDonante);
        establecerFechaCaducidad();
    }
    
    public void establecerDatos(String codigo, String tipoSang,  double volumen, String fechaExtraccion,  int idDonante){
        this.codigo = codigo;
        this.tipoSang = tipoSang;
        this.volumen = volumen;
        this.fechaExtraccion = LocalDate.parse(fechaExtraccion);
        this.idDonante = idDonante;
        this.estado = "Carentena";
    }
    
    public void establecerFechaCaducidad() {
        int diasVigencia = obtenerDiasVigencia();
        this.fechaCaducidad = fechaExtraccion.plusDays(diasVigencia);    
    }
    
    public String obtenerCodigo(){
        return codigo;
    }
    
    public String obtenerTipoSang(){
        return tipoSang;
    }
    
    public double obtenerVolumen(){
        return volumen;
    }
    
    public String obtenerFechaCaducidad(){
        return fechaCaducidad.toString();
    }
    
    public boolean estaCaducada(){
        LocalDate hoy =  LocalDate.now();
        boolean caducada=fechaCaducidad.isBefore(hoy);//como obtener la fecha actual y comparar con la fecha de vigencia
        return caducada;
    }
    
    public boolean almacenarUnidad(boolean pruebasVerif){
        if(!estaCaducada() && pruebasVerif){
            estado= "Disponible";
            return true;
        }
        return false;
    }
    
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String obtenerEstado() {
        return estado;
    }
    
    /*public String descartarUnidad (String razon){ //no seria en el sistema de gestion?
        estado="Descartada";
        return "Dercartada"; 
    }*/
    
    public abstract int obtenerDiasVigencia();

    public abstract String obtTempAlmacenamiento();

    public abstract String obtTipoComponente();
    
    public String obtenerResumen() {
        return "Unidad: " + codigo + " | Componente: " + obtTipoComponente()
            + " | Grupo: " + tipoSang
            + " | Volumen: " + volumen + " mL"
            + " | Extracción: " + fechaExtraccion
            + " | Caducidad: " + obtenerFechaCaducidad()
            + " | Vigencia: " + obtenerDiasVigencia() + " días"
            + " | Temp.: " + obtTempAlmacenamiento()
            + " | Donante ID: " + idDonante
            + " | Estado: " + estado;
    }
    
    
}
