public class PuntosPositivos {

    // Punto 1: Sumar puntos por victoria (ej. 3 puntos por victoria)
    public static int sumarPuntosVictoria(int puntosActuales, int victorias) {
        int puntosGanados = victorias * 3;
        return puntosActuales + puntosGanados;
    }

    // Punto 2: Sumar puntos por empate (ej. 1 punto por empate)
    public static int sumarPuntosEmpate(int puntosActuales, int empates) {
        int puntosGanados = empates * 1;
        return puntosActuales + puntosGanados;
    }
}