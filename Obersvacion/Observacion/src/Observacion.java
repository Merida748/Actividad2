public class Observacion {

    private double latitud;
    private double longitud;
    private String periodo;

    public Observacion(double latitud, double longitud, String periodo) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.periodo = periodo;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public String getPeriodo() {
        return periodo;
    }
}