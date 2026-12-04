/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class ConcentradoEritrocitario extends Hemocomponente  {
    private double hto;
    private double hb;
    
    public ConcentradoEritrocitario(String codigo, String tipoSang, double volumen,
        String fechaExtraccion, int idDonante, double hto, double hb) {
        super(codigo, tipoSang, volumen, fechaExtraccion, idDonante);
        establecerHto(hto);
        establecerHb(hb);
    }
    
    public void establecerHto(double hto){
        this.hto=hto;
    }
    
    public double obtenerHto(){
        return hto;
    }
    
    public void establecerHb(double hb){
        this.hb=hb;
    }
    
    public double obtenerHb(){
        return hb;
    }
    
    @Override
    public int obtenerDiasVigencia() {
        return 42;       
    }

    @Override
    public String obtTempAlmacenamiento() {
        return "+1°C-+6°C";
    }

    @Override
    public String obtTipoComponente() {     
        return "Concentrado eritrocitario";      
    }
    
    @Override
    public String obtenerResumen() {
        return super.obtenerResumen()  + "\nHto: " + hto + "%"+ "\nHb: " + hb +" g/dL";
    }
    
}
