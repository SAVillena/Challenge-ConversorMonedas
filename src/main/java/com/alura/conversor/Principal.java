package com.alura.conversor;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultarMoneda consulta = new ConsultarMoneda();
        Menu menu = new Menu(lectura);
        Historial historial = new Historial();

        int opcion = 0;

        while (opcion != 9) {
            opcion = menu.mostrarOpciones();

            if (opcion == -1)
                continue;

            if (opcion == 9) {
                System.out.println("Saliendo del programa, gracias por utilizar nuestros servicios");
                break;
            }

            if (opcion == 8) {
                historial.mostrarHistorial();
                continue;
            }

            String baseCode = "";
            String targetCode = "";

            switch (opcion) {
                case 1:
                    baseCode = "USD";
                    targetCode = "ARS";
                    break;
                case 2:
                    baseCode = "ARS";
                    targetCode = "USD";
                    break;
                case 3:
                    baseCode = "USD";
                    targetCode = "BRL";
                    break;
                case 4:
                    baseCode = "BRL";
                    targetCode = "USD";
                    break;
                case 5:
                    baseCode = "USD";
                    targetCode = "COP";
                    break;
                case 6:
                    baseCode = "COP";
                    targetCode = "USD";
                    break;
                case 7:
                    System.out.println("Ingrese el código de la moneda base (ej: USD, EUR, GBP):");
                    baseCode = lectura.next().toUpperCase();
                    System.out.println("Ingrese el código de la moneda a convertir (ej: ARS, BRL, JPY):");
                    targetCode = lectura.next().toUpperCase();
                    break;
                default:
                    System.out.println("Opción no válida");
                    continue;
            }

            System.out.println("Ingrese el valor que deseas convertir:");
            double cantidad = 0;
            try {
                cantidad = lectura.nextDouble();
                lectura.nextLine();
            } catch (Exception e) {
                System.out.println("Cantidad inválida.");
                lectura.nextLine();
                continue;
            }

            try {
                Moneda moneda = consulta.buscarMoneda(baseCode);
                if (moneda.conversion_rates().containsKey(targetCode)) {
                    double tasa = moneda.conversion_rates().get(targetCode);
                    double resultado = cantidad * tasa;

                    String mensajeFinal = String.format(
                            "El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]",
                            cantidad, baseCode, resultado, targetCode);
                    System.out.println(mensajeFinal);

                    historial.agregarRegistro(mensajeFinal);

                } else {
                    System.out.println("No se encontró la tasa de conversión para " + targetCode);
                }
            } catch (Exception e) {
                System.out.println("Error al consultar la API: " + e.getMessage());
            }
        }
        lectura.close();
    }
}
