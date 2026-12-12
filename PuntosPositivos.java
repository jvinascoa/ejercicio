package ejercicio;

import java.util.Scanner;

public class PuntosPositivos {

    // dev 1: Suma puntos por victoria (+3 puntos por cada victoria)
    public static int sumarPuntosVictoria(int puntosActuales, int victorias) {
        return puntosActuales + (victorias * 3);
    }

    // dev 2: Suma puntos por empate (+1 punto por cada empate)
    public static int sumarPuntosEmpate(int puntosActuales, int empates) {
        return puntosActuales + (empates * 1);
    }

    // dev 3: Resta puntos por penalización (-2 puntos por cada penalización)
    public static int restarPenalizacion(int puntosActuales, int penalizaciones) {
        return puntosActuales - (penalizaciones * 2);
    }

    // dev 4: Clasifica el nivel del jugador según el puntaje final prueba
    public static String clasificarNivel(int puntos) {
        if (puntos >= 15) {
            return "Experto";
        } else if (puntos >= 8) {
            return "Avanzado";
        } else if (puntos >= 3) {
            return "Intermedio";
        } else {
            return "Principiante";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int puntos = 0;

        System.out.print("Cantidad de victorias (dev 1): ");
        int victorias = scanner.nextInt();
        puntos = sumarPuntosVictoria(puntos, victorias);

        System.out.print("Cantidad de empates (dev 2): ");
        int empates = scanner.nextInt();
        puntos = sumarPuntosEmpate(puntos, empates);

        System.out.print("Cantidad de penalizaciones (dev 3): ");
        int penalizaciones = scanner.nextInt();
        puntos = restarPenalizacion(puntos, penalizaciones);

        String nivel = clasificarNivel(puntos);

        System.out.println("\n--- RESUMEN DEL JUGADOR ---");
        System.out.println("Puntaje total: " + puntos);
        System.out.println("Nivel clasificado (dev 4): " + nivel);

        scanner.close();
    }
}