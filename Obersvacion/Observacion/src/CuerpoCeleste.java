import java.util.ArrayList;

public class CuerpoCeleste {

    private String nombre;
    private double distancia;
    private String unidadDistancia;
    private String composicion;
    private ArrayList<Observacion> observaciones;

    public CuerpoCeleste(String nombre,
                         double distancia,
                         String unidadDistancia,
                         String composicion) {

        this.nombre = nombre;
        this.distancia = distancia;
        this.unidadDistancia = unidadDistancia;
        this.composicion = composicion;
        this.observaciones = new ArrayList<>();
    }

    public void agregarObservacion(Observacion o) {
        observaciones.add(o);
    }

    public double calcularDesplazamiento(Observacion o1, Observacion o2) {

        double diferenciaLat = o2.getLatitud() - o1.getLatitud();
        double diferenciaLon = o2.getLongitud() - o1.getLongitud();

        return Math.sqrt(Math.pow(diferenciaLat, 2) +
                         Math.pow(diferenciaLon, 2));
    }
}