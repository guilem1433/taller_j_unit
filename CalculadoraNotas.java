/**
 * Clase que se va a PROBAR en el taller (no modifique este archivo).
 *
 * Reglas del reglamento ficticio de la clase:
 *  - Las notas van de 0,0 a 5,0 (ambos incluidos). Fuera de ese rango es un dato inválido.
 *  - La nota definitiva pondera tres cortes: 30 % + 30 % + 40 %, redondeada a 2 decimales.
 *  - Estado: definitiva >= 3,0 -> "APROBADO"; >= 2,0 y < 3,0 -> "RECUPERACION"; menor que 2,0 -> "REPROBADO".
 *  - notaMinimaParaAprobar: nota que necesita en el tercer corte para llegar a 3,0 de definitiva.
 *    Si ya aprobó con cualquier nota (incluso 0,0) devuelve 0,0.
 *    Si ni con 5,0 alcanza, lanza IllegalStateException.
 */
public class CalculadoraNotas {

    public static final double MINIMA = 0.0;
    public static final double MAXIMA = 5.0;
    public static final double APRUEBA = 3.0;

    public static double promedioPonderado(double corte1, double corte2, double corte3) {
        validar(corte1);
        validar(corte2);
        validar(corte3);
        double definitiva = corte1 * 0.30 + corte2 * 0.30 + corte3 * 0.40;
        return Math.round(definitiva * 100.0) / 100.0;
    }

    public static String estado(double definitiva) {
        validar(definitiva);
        if (definitiva >= APRUEBA) {
            return "APROBADO";
        }
        if (definitiva >= 2.0) {
            return "RECUPERACION";
        }
        return "REPROBADO";
    }

    public static double notaMinimaParaAprobar(double corte1, double corte2) {
        validar(corte1);
        validar(corte2);
        double necesaria = (APRUEBA - corte1 * 0.30 - corte2 * 0.30) / 0.40;
        necesaria = Math.round(necesaria * 100.0) / 100.0;
        if (necesaria > MAXIMA) {
            throw new IllegalStateException("No es posible aprobar: se necesitaría " + necesaria);
        }
        return Math.max(necesaria, 0.0);
    }

    private static void validar(double nota) {
        if (Double.isNaN(nota) || nota < MINIMA || nota > MAXIMA) {
            throw new IllegalArgumentException("Nota fuera de rango (0,0 a 5,0): " + nota);
        }
    }
}
