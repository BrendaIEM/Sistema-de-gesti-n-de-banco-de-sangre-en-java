/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class PullConcentradoPlaq extends Hemocomponente  {

    public PullConcentradoPlaq(String codigo, String tipoSang, double volumen, String fechaExtraccion, int idDonante) {
        super(codigo, tipoSang, volumen, fechaExtraccion, idDonante);
    }

    @Override
    public int obtenerDiasVigencia() {
        return 5;
    }

    @Override
    public String obtTempAlmacenamiento() {
        return "20 °C y 24 °C";        
    }

    @Override
    public String obtTipoComponente(){
        return "Pull de Concentrado Plaquetario";
    }
    
}
