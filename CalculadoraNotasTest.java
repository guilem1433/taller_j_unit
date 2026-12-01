import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TALLER · clase 13. Complete cada prueba (reemplace fail("Pendiente") por su Arrange-Act-Assert).
 * Use los valores y las reglas escritos en CalculadoraNotas.java. NO modifique CalculadoraNotas.java.
 */
class CalculadoraNotasTest {

    private static final double DELTA = 0.001;

    // ================= PARTE A · promedioPonderado =================

    @Test
    @DisplayName("Notas normales: 4,0 / 3,0 / 5,0")
    void promedio_notasNormales_calculaPonderado() {
        // Arrange: 4,0*0,30 + 3,0*0,30 + 5,0*0,40 = 1,2 + 0,9 + 2,0 = 4,1
        double esperado = 4.1;
        // Act
        double resultado = CalculadoraNotas.promedioPonderado(4.0, 3.0, 5.0);
        // Assert
        assertEquals(esperado, resultado, DELTA);
    }

    @Test
    @DisplayName("Todas en cero")
    void promedio_todasEnCero_esCero() {
        double resultado = CalculadoraNotas.promedioPonderado(0.0, 0.0, 0.0);
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Todas en cinco")
    void promedio_todasEnCinco_esCinco() {
        double resultado = CalculadoraNotas.promedioPonderado(5.0, 5.0, 5.0);
        assertEquals(5.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Redondeo a dos decimales con 1,1 / 2,2 / 3,3")
    void promedio_conDecimales_redondeaADosDecimales() {
        // 1,1*0,30 + 2,2*0,30 + 3,3*0,40 = 0,33 + 0,66 + 1,32 = 2,31
        double resultado = CalculadoraNotas.promedioPonderado(1.1, 2.2, 3.3);
        assertEquals(2.31, resultado, DELTA);
    }

    @Test
    @DisplayName("El tercer corte pesa 40 %: 0 / 0 / 5")
    void promedio_tercerCortePesaCuarentaPorCiento() {
        // 0*0,30 + 0*0,30 + 5,0*0,40 = 2,0
        double resultado = CalculadoraNotas.promedioPonderado(0.0, 0.0, 5.0);
        assertEquals(2.0, resultado, DELTA);
    }

    // ================= PARTE B · estado (valores límite) =================

    @ParameterizedTest(name = "estado({0}) = {1}")
    @CsvSource({
        "5.0, APROBADO",
        "3.0, APROBADO",
        "2.99, RECUPERACION",
        "2.0, RECUPERACION",
        "1.99, REPROBADO",
        "0.0, REPROBADO"
    })
    void estado_valoresLimite(double definitiva, String esperado) {
        assertEquals(esperado, CalculadoraNotas.estado(definitiva));
    }

    // ================= PARTE C · datos inválidos =================

    @Test
    @DisplayName("Una nota mayor que 5,0 lanza IllegalArgumentException")
    void promedio_notaMayorACinco_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.promedioPonderado(5.1, 3.0, 3.0));
    }

    @Test
    @DisplayName("Una nota negativa lanza IllegalArgumentException")
    void promedio_notaNegativa_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.promedioPonderado(-0.1, 3.0, 3.0));
    }

    @Test
    @DisplayName("Una nota NaN lanza IllegalArgumentException")
    void promedio_notaNaN_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.promedioPonderado(Double.NaN, 3.0, 3.0));
    }

    @Test
    @DisplayName("estado con una definitiva fuera de rango lanza IllegalArgumentException")
    void estado_fueraDeRango_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraNotas.estado(5.1));
    }

    // ================= PARTE D · notaMinimaParaAprobar =================

    @Test
    @DisplayName("Con 3,0 y 3,0 necesita 3,0")
    void notaMinima_conDosCortes_calculaLaNecesaria() {
        // (3,0 - 3,0*0,30 - 3,0*0,30) / 0,40 = 1,2 / 0,4 = 3,0
        double resultado = CalculadoraNotas.notaMinimaParaAprobar(3.0, 3.0);
        assertEquals(3.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Con 2,0 y 2,0 necesita 4,5")
    void notaMinima_valorIntermedio() {
        // (3,0 - 0,6 - 0,6) / 0,40 = 1,8 / 0,4 = 4,5
        double resultado = CalculadoraNotas.notaMinimaParaAprobar(2.0, 2.0);
        assertEquals(4.5, resultado, DELTA);
    }

    @Test
    @DisplayName("Si ya aprobó devuelve 0,0")
    void notaMinima_yaAprobado_devuelveCero() {
        // (3,0 - 1,5 - 1,5) / 0,40 = 0,0
        double resultado = CalculadoraNotas.notaMinimaParaAprobar(5.0, 5.0);
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Si ni con 5,0 alcanza lanza IllegalStateException")
    void notaMinima_imposible_lanzaExcepcion() {
        // (3,0 - 0,3 - 0,3) / 0,40 = 6,0 > 5,0
        assertThrows(IllegalStateException.class,
                () -> CalculadoraNotas.notaMinimaParaAprobar(1.0, 1.0));
    }

    // ================= PARTE E · SUS pruebas propias (mínimo 2) =================

    @Test
    @DisplayName("promedioPonderado valida también el segundo y el tercer corte")
    void promedio_notaInvalidaEnSegundoOTercerCorte_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.promedioPonderado(3.0, 5.1, 3.0));
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.promedioPonderado(3.0, 3.0, -0.1));
    }

    @Test
    @DisplayName("notaMinimaParaAprobar con una nota fuera de rango lanza IllegalArgumentException")
    void notaMinima_notaFueraDeRango_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.notaMinimaParaAprobar(5.1, 3.0));
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraNotas.notaMinimaParaAprobar(3.0, -0.1));
    }
}
