/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class PersonaLab extends Persona {
    private String rol; //TLC o quimico, medico, jefatura 

    public PersonaLab(int id, String nombre, String rol) {
        super(id, nombre);
        establecerRol(rol);
    }
    
    public void establecerRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String ObtenerRol() {
        return rol;
    }
    
    
}
