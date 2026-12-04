package poo;

public class PruebaGestionBanco {

    public static void main(String[] args) {
        GestionBanco bancoSangre = new GestionBanco();

        PersonaLab tecnico = new PersonaLab(010,"Mayrin Jimenez","TLC");
        Donante donante = new Donante("Masculino", 01,"Carlos Ruiz", 22,73.0, 1.80, "O+", "Ninguna");

        bancoSangre.registrarPersonal(tecnico);
        bancoSangre.registrarDonante(donante);
        
        Hemocomponente[] derivados = {
            new ConcentradoEritrocitario("1947532942", "O+", 455.0, "2026-11-25", 201, 41, 15.5),
            new PlasmaFrescoCongelado("1943572481","O+", 200.0, "2026-11-25", 201),
            new ConcentradoPlaquetario("1947532948", "O+", 59.0, "2026-11-25", 201, 6.3)
        };
        int registradas= bancoSangre.registrarFraccionamiento(derivados);
        System.out.println("Unidades registradas en cuarentena: " + registradas);

        PruebasLabDonante pruebasAprobadas = new PruebasLabDonante(donante, 15.5,41,  true, true, true, true);
        System.out.println(bancoSangre.registrarPruebasLabDonante(pruebasAprobadas, derivados[0]));

        // descartar una unidad 
        System.out.println(bancoSangre.descartarUnidad(derivados[2], "Temperatura de transporte fuera del rango"));

        // unidades disponibles
        Hemocomponente[] disponibles = bancoSangre.buscarUnidadesDisp();
        System.out.println("Unidades disponibles: " + disponibles.length);
        for (int i = 0; i < disponibles.length; i++) {
            System.out.println(disponibles[i].obtenerResumen());
        }

        //PruebasCompatibilidad compat = new PruebasCompatibilidad("O+", 901, "Lucía Méndez", derivados[0].obtTipoComponente(), 
          //  tecnico, true, true, true, true, true, true, true, true);
        //System.out.println(bancoSangre.registrarPruebasDonRecep(compat, derivados[0]));
    }
}