public class AppObservatorio {

    public static void main(String[] args) {

        CuerpoCeleste estrella = new CuerpoCeleste(
                "Estrella X",
                4.2,
                "años luz",
                "Gases"
        );

        Observacion obs1 = new Observacion(10.5, 20.3, "Enero");
        Observacion obs2 = new Observacion(12.0, 23.0, "Marzo");

        estrella.agregarObservacion(obs1);
        estrella.agregarObservacion(obs2);

        double desplazamiento =
                estrella.calcularDesplazamiento(obs1, obs2);

        System.out.printf("Desplazamiento entre observaciones: %.2f grados%n",
                desplazamiento);
    }
}