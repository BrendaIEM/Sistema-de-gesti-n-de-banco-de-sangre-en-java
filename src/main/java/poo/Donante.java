/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class Donante extends Persona{
    private String sexo;
    private int edad;
    private double peso;
    private double  altura;
    private String tipoSang;
    private  String ultimaDonacion;

    public Donante(String sexo, int id, String nombre, int edad, double peso,
            double altura, String tipoSang, String ultimaDonacion) {
        super(id, nombre);
        establecerDatosDonante(sexo, edad, peso,altura, tipoSang,ultimaDonacion);
    }
    
    public void establecerDatosDonante(String sexo, int edad, double peso,
            double altura, String tipoSang, String ultimaDonacion){
        this.sexo=sexo;
        this.edad=edad;
        this.peso=peso;
        this.altura=altura;
        this.tipoSang=tipoSang;
        this.ultimaDonacion= ultimaDonacion;
    }
    
     public String obtenerSexo(){
        return sexo;
    }
    
    public int obtenerEdad(){
        return edad;
    }
    
    public double obtenerPeso(){
        return peso;
    }
    
    public double obtenerAltura(){
        return altura;
    }
    
    public String obtenerFechaUltimaDonacion(){
        return ultimaDonacion;
    }
    
    public String obtenerTipoSang() { 
        return tipoSang;
    }

    @Override
    public String ObtenerRol() {
       return "Donante";
    }
}
 
