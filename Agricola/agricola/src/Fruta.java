import java.util.ArrayList;

public class Fruta {

    private String nombre;
    private double hectareas;
    private double costoProduccionTonelada;
    private double precioVentaTonelada;
    private ArrayList<PeriodoCosecha> periodos;

    public Fruta(String nombre, double hectareas,
                 double costoProduccionTonelada,
                 double precioVentaTonelada) {

        this.nombre = nombre;
        this.hectareas = hectareas;
        this.costoProduccionTonelada = costoProduccionTonelada;
        this.precioVentaTonelada = precioVentaTonelada;
        this.periodos = new ArrayList<>();
    }

    public void agregarPeriodo(PeriodoCosecha p) {
        periodos.add(p);
    }

    public void eliminarPeriodo(PeriodoCosecha p) {
        periodos.remove(p);
    }

    public double getHectareas() {
        return hectareas;
    }

    public double getCostoProduccionTonelada() {
        return costoProduccionTonelada;
    }

    public double getPrecioVentaTonelada() {
        return precioVentaTonelada;
    }
}