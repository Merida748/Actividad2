public class PeriodoCosecha {

    private String nombrePeriodo;
    private double cantidadEstimadaPorHectarea; // toneladas
    private Fruta fruta;

    public PeriodoCosecha(String nombrePeriodo,
                          double cantidadEstimadaPorHectarea,
                          Fruta fruta) {

        this.nombrePeriodo = nombrePeriodo;
        this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
        this.fruta = fruta;
    }

    // Producción total del periodo
    public double calcularProduccionTotal() {
        return fruta.getHectareas() * cantidadEstimadaPorHectarea;
    }

    // Costo total del periodo
    public double calcularCostoTotal() {
        return calcularProduccionTotal() * fruta.getCostoProduccionTonelada();
    }

    // Ganancia estimada
    public double calcularGananciaEstimada() {
        double ingreso = calcularProduccionTotal() * fruta.getPrecioVentaTonelada();
        return ingreso - calcularCostoTotal();
    }
}