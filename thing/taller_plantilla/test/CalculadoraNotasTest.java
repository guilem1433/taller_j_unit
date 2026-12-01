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
        // TODO: calcule a mano el resultado esperado (30 % + 30 % + 40 %) y verifíquelo con assertEquals
        fail("Pendiente");
    }

    @Test
    @DisplayName("Todas en cero")
    void promedio_todasEnCero_esCero() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Todas en cinco")
    void promedio_todasEnCinco_esCinco() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Redondeo a dos decimales con 1,1 / 2,2 / 3,3")
    void promedio_conDecimales_redondeaADosDecimales() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("El tercer corte pesa 40 %: 0 / 0 / 5")
    void promedio_tercerCortePesaCuarentaPorCiento() {
        fail("Pendiente");
    }

    // ================= PARTE B · estado (valores límite) =================

    @ParameterizedTest(name = "estado({0}) = {1}")
    @CsvSource({
        // TODO: agregue una fila por cada valor límite: 5.0, 3.0, 2.99, 2.0, 1.99 y 0.0, p. ej.  "3.0, APROBADO"
        "5.0, PENDIENTE"
    })
    void estado_valoresLimite(double definitiva, String esperado) {
        fail("Pendiente");
    }

    // ================= PARTE C · datos inválidos =================

    @Test
    @DisplayName("Una nota mayor que 5,0 lanza IllegalArgumentException")
    void promedio_notaMayorACinco_lanzaExcepcion() {
        // TODO: use assertThrows(IllegalArgumentException.class, () -> ...)
        fail("Pendiente");
    }

    @Test
    @DisplayName("Una nota negativa lanza IllegalArgumentException")
    void promedio_notaNegativa_lanzaExcepcion() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Una nota NaN lanza IllegalArgumentException")
    void promedio_notaNaN_lanzaExcepcion() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("estado con una definitiva fuera de rango lanza IllegalArgumentException")
    void estado_fueraDeRango_lanzaExcepcion() {
        fail("Pendiente");
    }

    // ================= PARTE D · notaMinimaParaAprobar =================

    @Test
    @DisplayName("Con 3,0 y 3,0 necesita 3,0")
    void notaMinima_conDosCortes_calculaLaNecesaria() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Con 2,0 y 2,0 necesita 4,5")
    void notaMinima_valorIntermedio() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Si ya aprobó devuelve 0,0")
    void notaMinima_yaAprobado_devuelveCero() {
        fail("Pendiente");
    }

    @Test
    @DisplayName("Si ni con 5,0 alcanza lanza IllegalStateException")
    void notaMinima_imposible_lanzaExcepcion() {
        fail("Pendiente");
    }

    // ================= PARTE E · SUS pruebas propias (mínimo 2) =================
    // TODO: escriba al menos dos pruebas más que usted considere importantes (con @Test y @DisplayName).
}
