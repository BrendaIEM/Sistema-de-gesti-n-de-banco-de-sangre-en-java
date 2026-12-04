/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class ConcentradoPlaquetario extends Hemocomponente  {
    
    private double recuentoPlaquetario;//FALTA ESTABLECERLO

    public ConcentradoPlaquetario(String codigo, String tipoSang, double volumen, String fechaExtraccion, int idDonante, double recuentoPlaquetario) {
        super(codigo, tipoSang, volumen, fechaExtraccion, idDonante);
        establecerRecPlaq(recuentoPlaquetario);
    }

    public void establecerRecPlaq(double recuentoPlaquetario) {
        this.recuentoPlaquetario = recuentoPlaquetario;
    }
        
    public double obtenerRecuentoPlaquetario() {
        return recuentoPlaquetario;
    }
    
     @Override
    public int obtenerDiasVigencia() {
        return 5;  
    }

    @Override
    public String obtTempAlmacenamiento() {
        return "20°C-24°";
    }

    @Override
    public String obtTipoComponente() {
         return "ConcentradoPlaquetario";
    }
    
    @Override
    public String obtenerResumen() {
        return super.obtenerResumen()  + " | Recuento Plaquetario: " + recuentoPlaquetario + "x10^10";
    }
    
}
