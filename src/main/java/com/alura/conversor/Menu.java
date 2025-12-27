package com.alura.conversor;

import java.util.Scanner;

public class Menu {
    private final Scanner lectura;

    public Menu(Scanner lectura) {
        this.lectura = lectura;
    }

    public int mostrarOpciones() {
        System.out.println("*************************************************");
        System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println("\n1) Dólar => Peso argentino");
        System.out.println("2) Peso argentino => Dólar");
        System.out.println("3) Dólar => Real brasileño");
        System.out.println("4) Real brasileño => Dólar");
        System.out.println("5) Dólar => Peso colombiano");
        System.out.println("6) Peso colombiano => Dólar");
        System.out.println("7) Otra conversión (ingresar códigos manualmente)");
        System.out.println("8) Ver historial de conversiones");
        System.out.println("9) Salir");
        System.out.println("Elija una opción válida:");
        System.out.println("*************************************************");

        try {
            int opcion = lectura.nextInt();
            lectura.nextLine();
            return opcion;
        } catch (Exception e) {
            System.out.println("Por favor, ingrese un número válido.");
            lectura.nextLine();
            return -1;
        }
    }
}
