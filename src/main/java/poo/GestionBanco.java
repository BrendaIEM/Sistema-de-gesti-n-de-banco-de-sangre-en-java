package poo;

public class GestionBanco {
    private Donante[] donantes = new Donante[50];
    private Hemocomponente[] unidadesSanguineas = new Hemocomponente[50];;
    private Persona[] personal= new Persona[15];
    private PruebasLabDonante[] pruebasLab;
    private PruebasCompatibilidad[] pruebasCompatibilidad =new PruebasCompatibilidad[50];;
    private int cantPruebasCompat;
    private int cantUnidades;
    private int cantPersonal;
    private int cantDonantes;
    private int cantPruebasLab;
    
    public boolean registrarDonante(Donante donante) {
        if (donante == null || cantDonantes >= donantes.length) {
            return false;
        }
        donantes[cantDonantes] = donante;
        cantDonantes++;
        return true;
    }

    public boolean registrarPersonal(Persona personal) {
        if (personal == null || cantPersonal >= this.personal.length) {
            return false;
        }
        this.personal[cantPersonal] = personal;
        cantPersonal++;
        return true;
    }

    public boolean registrarHemocomponente(Hemocomponente unidad) {
        if (unidad == null || cantUnidades >= unidadesSanguineas.length) {
            return false;
        }
        unidadesSanguineas[cantUnidades] = unidad;
        cantUnidades++;
        return true;
    }

    // dividir los hemocomponentes 
    public int registrarFraccionamiento(Hemocomponente[] derivados) {
        if (derivados == null) {
            return 0;
        }
        int registrados = 0;
        for (int i = 0; i < derivados.length; i++) {
            Hemocomponente comp = derivados[i];
            if (registrarHemocomponente(comp)) {
                registrados++;
            }
        }
        return registrados;
    } //imprimir se registraron tantos

    public String registrarPruebasLabDonante(PruebasLabDonante pruebas, Hemocomponente unidad) {
        if (pruebas == null) {
            return "Error: no se proporcionaron pruebas de laboratorio.";
        }
        if (cantPruebasLab < pruebasLab.length) {
            pruebasLab[cantPruebasLab] = pruebas;
            cantPruebasLab++;
        }
        if (unidad != null) {
            return liberarUnidad(unidad, pruebas);
        }
        return pruebas.obtenerResumenPruebas();
    }
    
    public String liberarUnidad(Hemocomponente unidad, PruebasLabDonante pruebas) {
        if ("Descartada".equalsIgnoreCase(unidad.obtenerEstado()) || "Transfundida".equalsIgnoreCase(unidad.obtenerEstado())) {
            return "Unidad " + unidad.obtenerCodigo() + " no puede liberarse (estado actual: " + unidad.obtenerEstado() + ")";
        }

        if (unidad.estaCaducada()) {
            unidad.cambiarEstado("Descartada");
            return "Unidad " + unidad.obtenerCodigo() + " caducada (venció el " + unidad.obtenerFechaCaducidad() + ")";
        }

        if (pruebas == null || !pruebas.pruebasAprobadas()) {
            return "Unidad" + unidad.obtenerCodigo()  + "estado:" + unidad.obtenerEstado() + "pruebas de laboratorio no aprobadas.";
        }

        unidad.cambiarEstado("Disponible");
        return "Unidad " + unidad.obtenerCodigo() + "(" + unidad.obtTipoComponente() +") nuevo estado: Disponible.";
    }

    public String descartarUnidad(Hemocomponente unidad, String razon) {
        if (unidad == null) {
            return "Error: no hay unidad sanguinea";
        }
        if ("Transfundida".equalsIgnoreCase(unidad.obtenerEstado())) {
            return "Unidad " + unidad.obtenerCodigo()  + " ya fue transfundida";
        }
        if ("Descartada".equalsIgnoreCase(unidad.obtenerEstado())) {
            return "Unidad " + unidad.obtenerCodigo() + " ya fue Descartada.";
        }

        String motivo = razon; 
        unidad.cambiarEstado("Descartada");
        return "Unidad " + unidad.obtenerCodigo() + " (" + unidad.obtTipoComponente() + ") DESCARTADA | Motivo: " + motivo;
    }

    public String registrarPruebasDonRecep(PruebasCompatibilidad pruebas, Hemocomponente unidad) {
        if (pruebas == null) {
            return "Error: no se proporcionaron pruebas de compatibilidad.";
        }
        if (cantPruebasCompat < pruebasCompatibilidad.length) {
            pruebasCompatibilidad[cantPruebasCompat] = pruebas;
            cantPruebasCompat++;
        }

        if (unidad != null && pruebas.esCompatible() && "Disponible".equalsIgnoreCase(unidad.obtenerEstado()) && !unidad.estaCaducada()) {
            unidad.cambiarEstado("Reservada");
            return pruebas.obtenerResumenCompatibilidad() + "Unidad " + unidad.obtenerCodigo() + " RESERVADA.";
        }
        return pruebas.obtenerResumenCompatibilidad() + "Unidad no reservada.";
    }

    public Hemocomponente buscarUnidad(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (int i = 0; i < cantUnidades; i++) {
            if (codigo.equalsIgnoreCase(unidadesSanguineas[i].obtenerCodigo())) {
                return unidadesSanguineas[i];
            }
        }
        return null;
    }

    public Hemocomponente[] buscarUnidadesDisp() {
        int disp = 0;
        Hemocomponente[] resultado = new Hemocomponente[50];
        for (int i = 0; i < cantUnidades; i++) {
            Hemocomponente unidad = unidadesSanguineas[i];
            if (!unidad.estaCaducada() && "Disponible".equalsIgnoreCase(unidad.obtenerEstado())) {
                resultado[disp] = unidad;
                disp++;
            }
        }
        return resultado;
    }
}

//crear etiquetas para los hecomocomponenetes
//imprimir hoja autoexclucion
//imagen codigo de barras