/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;
/**
 *
 * @author enrri
 */
public class PlasmaFrescoCongelado extends Hemocomponente {

    public PlasmaFrescoCongelado(String codigo, String tipoSang, double volumen, String fechaExtraccion, int idDonante) {
        super(codigo, tipoSang, volumen, fechaExtraccion, idDonante);
    }

    @Override
    public int obtenerDiasVigencia() {
       return 365;
    }

    @Override
    public String obtTempAlmacenamiento() {
        return "-18°C";
    }

    @Override
    public String obtTipoComponente() {
        return "Plasma fresco congelado";
    }
    
}
