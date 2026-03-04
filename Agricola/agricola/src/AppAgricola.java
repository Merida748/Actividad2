public class AppAgricola {

    public static void main(String[] args) {

        Fruta manzana = new Fruta("Manzana", 10, 3000, 4500);

        PeriodoCosecha periodo1 = new PeriodoCosecha("Primavera", 8, manzana);
        manzana.agregarPeriodo(periodo1);

        System.out.printf("Producción total: %.2f toneladas%n",
                periodo1.calcularProduccionTotal());

        System.out.printf("Costo total del periodo: $%.2f%n",
                periodo1.calcularCostoTotal());

        System.out.printf("Ganancia estimada: $%.2f%n",
                periodo1.calcularGananciaEstimada());
    }
}