/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author enrri
 */
public class PruebasLabDonante {
    private Donante donante;
    private double hb;
    private int hto;
    final int HTO_MUJER_MIN =36;
    final int HTO_MUJER_MAX =46;
    final int HTO_HOMBRE_MIN =40;
    final int HTO_HOMBRE_MAX =52;
    final double HB_MUJER_MIN =12.0;
    final double HB_MUJER_MAX =15.5;
    final double HB_HOMBRE_MIN =13.5;
    final double HB_HOMBRE_MAX =17.5;
    private boolean pruebasSerologicas;
    private boolean pruebaNatNeg;
    private boolean grupoConfirmado;
    private boolean rhConfirmado;

    public PruebasLabDonante(Donante donante, double hemoglobina, int hto, boolean pruebasSerologicas, 
            boolean pruebaNatNegativa, boolean grupoConfirmado, boolean RhConfirmado) {
        this.donante = donante;
        this.hb = hemoglobina;
        this.hto=hto;
        this.pruebasSerologicas = pruebasSerologicas;
        this.grupoConfirmado = grupoConfirmado;
        this.rhConfirmado=RhConfirmado;
        this.pruebaNatNeg= pruebaNatNegativa;
    }

    public boolean hbValido() {
        if (donante == null || donante.obtenerSexo() == null) {
            return false;
        }
        String sexo = donante.obtenerSexo();
        if ("Femenino".equalsIgnoreCase(sexo)) {
            if(hb >= HB_MUJER_MIN && hb <= HB_MUJER_MAX)
                return true;
        }
        if ("Masculino".equalsIgnoreCase(sexo)) {
            if(hb >= HB_HOMBRE_MIN && hb <= HB_HOMBRE_MAX)
                return true;
        }
        return false;
    }
    
    public boolean htoValido() {
        if (donante == null || donante.obtenerSexo() == null) {
            return false;
        }
        String sexo = donante.obtenerSexo();
        if ("Femenino".equalsIgnoreCase(sexo)) {
            if(hto >= HTO_MUJER_MIN && hto <= HTO_MUJER_MAX)
                return true;
        }
        if ("Masculino".equalsIgnoreCase(sexo)) {
           if(hto >= HTO_HOMBRE_MIN && hto <= HTO_HOMBRE_MAX)
               return true;
        }
        return false;
    }
    
    public boolean pruebasAprobadas() {
        if (donante == null) {
            return false;
        }
        if(hbValido()&& htoValido() && pruebasSerologicas
            && pruebaNatNeg && grupoConfirmado && rhConfirmado)
            return true;
        return false;
    }

    public String obtenerResumenPruebas() {
        String estado = pruebasAprobadas() ? "APROBADAS" : "NO APROBADAS";
        String nombreDonante = (donante != null) ? donante.obtenerNombre() : "Sin asignar";

        return "Donante: " + nombreDonante
                + " | Hb: " + hb + " g/dL"
                + " | Hb: " + hto + "%"
                + " | Serología negativa: " + (pruebasSerologicas? "Sí" : "No")
                + " | NAT negativa: " + (pruebaNatNeg ? "Sí" : "No")
                + " | Grupo/RH confirmados: " + ((grupoConfirmado && rhConfirmado) ? "Sí" : "No")
                + " | Resultado: " + estado;
    }
}

