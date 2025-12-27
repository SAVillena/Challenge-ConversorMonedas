package com.alura.conversor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Historial {
    private final List<String> registros = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void agregarRegistro(String mensaje) {
        String timestamp = LocalDateTime.now().format(formatter);
        String registro = String.format("[%s] %s", timestamp, mensaje);
        registros.add(registro);
    }

    public void mostrarHistorial() {
        System.out.println("\n--- Historial de Conversiones ---");
        if (registros.isEmpty()) {
            System.out.println("No hay conversiones registradas aún.");
        } else {
            for (String registro : registros) {
                System.out.println(registro);
            }
        }
        System.out.println("---------------------------------");
    }
}
