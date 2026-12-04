/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class PruebasCompatibilidad {
    private String tipoSangRecep;
    private int idReceptor;
    private String nombreReceptor;
    private PersonaLab responsable;
    private String hemocomponente;
    private boolean reconfirmacionTipoSangUnidad;
    private boolean clasificacionDirecta;
    private boolean clasificacionInversa;
    private boolean acIrregularesNeg;
    private boolean pruebaCompMayor;
    private boolean pruebaCompMenor;
    private boolean autotestigoNeg;
    private boolean coombsNeg= false; //solo en caso de que el autotestigo o prueba cruzada sea incompatible
    private boolean pruebaCruzadaSinAglutinacion;
    private String motivoIncompatibilidad= "";
    private boolean requiereCoombs;
    
    //cuando hay incompatibilidad
    public PruebasCompatibilidad(boolean coombsNeg , String motivoIncompatibilidad,  boolean requiereCoombs, String tipoSangRecep, int idReceptor, String nombreReceptor,
            String hemocomponente, PersonaLab responsable,
            boolean reconfirmacionTipoSangUnidad, boolean clasificacionDirecta,
            boolean clasificacionInversa, boolean AcIrregularesNeg,
            boolean pruebaCompMayor, boolean pruebaCompMenor,
            boolean autotestigoNeg, boolean pruebaCruzadaSinAglutinacion) {
        
        establecerDatos(tipoSangRecep,idReceptor, nombreReceptor,hemocomponente, responsable,
            reconfirmacionTipoSangUnidad, clasificacionDirecta, clasificacionInversa, acIrregularesNeg,
            pruebaCompMayor, pruebaCompMenor, autotestigoNeg, pruebaCruzadaSinAglutinacion);
        
        establecerDatosImcompatibilidad(coombsNeg , motivoIncompatibilidad, requiereCoombs);
    }
    
    public void establecerDatos(String tipoSangRecep, int idReceptor, String nombreReceptor,
            String hemocomponente, PersonaLab responsable,
            boolean reconfirmacionTipoSangUnidad, boolean clasificacionDirecta,
            boolean clasificacionInversa, boolean acIrregularesNeg,
            boolean pruebaCompMayor, boolean pruebaCompMenor,
            boolean autotestigoNeg, boolean pruebaCruzadaSinAglutinacion){
        
        this.tipoSangRecep = tipoSangRecep;
        this.idReceptor = idReceptor;
        this.nombreReceptor = nombreReceptor;
        this.hemocomponente = hemocomponente;
        this.responsable = responsable;
        this.reconfirmacionTipoSangUnidad = reconfirmacionTipoSangUnidad;
        this.clasificacionDirecta = clasificacionDirecta;
        this.clasificacionInversa = clasificacionInversa;
        this.acIrregularesNeg= acIrregularesNeg;
        this.pruebaCompMayor = pruebaCompMayor;
        this.pruebaCompMenor = pruebaCompMenor;
        this.autotestigoNeg = autotestigoNeg;
        this.pruebaCruzadaSinAglutinacion = pruebaCruzadaSinAglutinacion;
        
    }
    
    public void establecerDatosImcompatibilidad(boolean coombsNeg , String motivoIncompatibilidad,  boolean requiereCoombs){
        this.coombsNeg =coombsNeg;
        this.motivoIncompatibilidad = motivoIncompatibilidad;
        this.requiereCoombs=requiereCoombs;      
    }
      
    public boolean clasificacionSanguineaValida(){ // 
        if(clasificacionDirecta && clasificacionInversa && reconfirmacionTipoSangUnidad)
            return true;
        return false;
    }
    
    public boolean pruebasCruzadasCompatibles(){
        if(pruebaCompMayor && pruebaCompMenor && autotestigoNeg && pruebaCruzadaSinAglutinacion)
            return true;
        return false;
    }

    public boolean esCompatible(){
        if(pruebasCruzadasCompatibles() && clasificacionSanguineaValida() && acIrregularesNeg== true)
            return true;
        else if(!pruebasCruzadasCompatibles() && clasificacionSanguineaValida() && acIrregularesNeg== true && coombsNeg==true){
            return true;
        }
        return false;
    }
    
    public String obtenerResumenCompatibilidad() {
        String estado="";
        String infoCoombs = "";
        String nombreTlc = "";
        if (esCompatible())
            estado= "COMPATIBLE";
        else 
            estado= "INCOMPATIBLE";
        
        if(requiereCoombs){
            if(coombsNeg)
                infoCoombs= "Verificado  y negativo " ;
            else
                infoCoombs= "Verificado y positivo";
        }
        else 
            infoCoombs="No requerido";
     
        if(responsable!= null)
           nombreTlc= responsable.obtenerNombre();
        else
            nombreTlc="No asignado";

        return "Receptor: " + nombreReceptor + " (ID: " + idReceptor + ", Grupo: " + tipoSangRecep + ")"
                + " | Hemocomponente: " + hemocomponente
                + " | TLC: " + nombreTlc
                + " | Clasificación válida: " + (clasificacionSanguineaValida() ? "Sí" : "No")
                + " | Pruebas cruzadas OK: " + (pruebasCruzadasCompatibles() ? "Sí" : "No")
                + " | Coombs: " + infoCoombs
                + (!motivoIncompatibilidad.isEmpty() ? " | Observación: " + motivoIncompatibilidad : "")
                + " | Conclusión: " + estado;
    }
}