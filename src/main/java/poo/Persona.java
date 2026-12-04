/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public abstract class Persona {
    private int id; //curp para donante, matricula para personal lab
    private String nombre;
    
    public Persona(int id, String nombre){
      EstablecerDatos(id, nombre);
    }
    
    public void EstablecerDatos(int  id , String nombre){
        this.id=id;
        this.nombre=nombre;
    }
    public int obtenerId(){
        return id;
    }
    
    public String obtenerNombre(){
        return nombre;
    }
    
   public String obtenerDatos() {
    return "ID: " + obtenerId() + " | Nombre: " + obtenerNombre();
    }  
    public abstract String ObtenerRol();
}
