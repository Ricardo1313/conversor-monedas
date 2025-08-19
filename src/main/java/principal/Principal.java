package principal;

import service.ConsultaTasaCambio;
import model.Moneda;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        ConsultaTasaCambio consulta = new ConsultaTasaCambio();
        Scanner lectura = new Scanner(System.in);
        int opcion = 0;
        String menu = """
                ************************************************
                Sea bienvenido/a al Conversor de Moneda

                1) Dólar => Peso argentino
                2) Peso argentino => Dólar
                3) Dólar => Real brasileño
                4) Real brasileño => Dólar
                5) Dólar => Peso colombiano
                6) Peso colombiano => Dólar
                7) Salir
                Elija una opción válida:
                ************************************************
                """;

        while (opcion != 7) {
            System.out.println(menu);
            opcion = lectura.nextInt();

            if (opcion == 7) {
                System.out.println("Gracias por usar el conversor. ¡Hasta pronto!");
                break;
            }

            String monedaBase = "";
            String monedaObjetivo = "";

            switch (opcion) {
                case 1:
                    monedaBase = "USD";
                    monedaObjetivo = "ARS";
                    break;
                case 2:
                    monedaBase = "ARS";
                    monedaObjetivo = "USD";
                    break;
                case 3:
                    monedaBase = "USD";
                    monedaObjetivo = "BRL";
                    break;
                case 4:
                    monedaBase = "BRL";
                    monedaObjetivo = "USD";
                    break;
                case 5:
                    monedaBase = "USD";
                    monedaObjetivo = "COP";
                    break;
                case 6:
                    monedaBase = "COP";
                    monedaObjetivo = "USD";
                    break;
                default:
                    System.out.println("Opción no válida");
                    continue;
            }

            System.out.println("Ingrese el valor que desea convertir:");
            double cantidad = lectura.nextDouble();

            try {
                Moneda moneda = consulta.buscaTasaCambio(monedaBase, monedaObjetivo);
                double resultado = cantidad * moneda.conversion_rate();
                System.out.println("El valor " + cantidad + " [" + monedaBase +
                        "] corresponde al valor final de " + resultado + " [" + monedaObjetivo + "]");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
                System.out.println("Finalizando la aplicación.");
            }
        }
    }
}