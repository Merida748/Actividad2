import java.time.LocalDate;

public class App {
    public static void main(String[] args) {

        Prenda prenda1 = new Prenda(
                "Camisa Casual",
                "Algodón",
                200.0,
                "Masculino",
                "Verano"
        );

        Lote lote1 = new Lote(
                101,
                50,
                LocalDate.now(),
                prenda1
        );

        System.out.println("Costo producción lote: $" + lote1.calcularCostoProduccionLote());
        System.out.println("Monto recuperación lote: $" + lote1.calcularMontoRecuperacion());
    }
}
