/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;
import java.util.Arrays;

/**
 *
 * @author enrri
 */
public class ValidacionDonante {
    private Donante donante;
    private final int EDAD_MIN =18;
    private final int EDAD_MAX =65;
    private  final double PESO_MIN= 50.0;
    private final double ALTURA_MIN= 1.50;
    private boolean signosVitalesValidados;
    private boolean requisitosIsoCumplidos;
    private boolean folletoAutoexclusionValido;
    private boolean apto;
    private String[] motivosRechazo;
    private int cantMotivosRechazo;
    
    public ValidacionDonante(Donante donante, boolean folletoAutoexclusionValido, boolean requisitosIsoCumplidos) {
        this.donante = donante;
        this.requisitosIsoCumplidos= requisitosIsoCumplidos;
        motivosRechazo = new String[10];
        this.folletoAutoexclusionValido= folletoAutoexclusionValido;
        cantMotivosRechazo = 0;
    }
    
    private void agregarRazonRechazo(String motivo) {
        if (cantMotivosRechazo < motivosRechazo.length) {
            motivosRechazo[cantMotivosRechazo] = motivo;
            cantMotivosRechazo++;
        }
    }
    
    public void evaluarRequisitos(){
       if (donante.obtenerEdad()< EDAD_MIN && donante.obtenerEdad()> EDAD_MAX)
          agregarRazonRechazo("Edad fuera de rango (" + donante.obtenerEdad() + " años)"); 
    
        if(donante.obtenerPeso() < PESO_MIN)
            agregarRazonRechazo("Peso insuficiente (" + donante.obtenerPeso() + " kg)");
        
        if(donante.obtenerAltura() < ALTURA_MIN)
            agregarRazonRechazo("Altura fuera de rango");
        
        if(!folletoAutoexclusionValido)
             agregarRazonRechazo("folleto de autoexclusion invalido");
    
    }
    
    public String[] obtMotivosRechazo() {
        return Arrays.copyOf(motivosRechazo, cantMotivosRechazo);
    }
   
    public boolean AprobarRequisitos(){
        if (cantMotivosRechazo==0 && requisitosIsoCumplidos){
            apto=true;
            return apto;
        }
        return false;
    }
      
}
