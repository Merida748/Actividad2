import java.time.LocalDate;

public class Lote {

    private int numeroLote;
    private int numeroPiezas;
    private LocalDate fechaFabricacion;
    private Prenda prenda;

    public Lote(int numeroLote, int numeroPiezas, LocalDate fechaFabricacion, Prenda prenda) {
        this.numeroLote = numeroLote;
        this.numeroPiezas = numeroPiezas;
        this.fechaFabricacion = fechaFabricacion;
        this.prenda = prenda;
    }

    public double calcularCostoProduccionLote() {
        return prenda.getCostoProduccion() * numeroPiezas;
    }

    public double calcularMontoRecuperacion() {
        return prenda.calcularPrecioVentaLote() * numeroPiezas;
    }
}