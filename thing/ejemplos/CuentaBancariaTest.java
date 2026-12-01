import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas del ejemplo guiado. Patrón de cada prueba: Arrange (preparar), Act (actuar), Assert (verificar). */
class CuentaBancariaTest {

    private CuentaBancaria cuenta;

    @BeforeEach
    void preparar() {
        cuenta = new CuentaBancaria("Ana Gómez", 100_000);   // cada prueba parte de una cuenta nueva
    }

    @Test
    @DisplayName("Una cuenta nueva conserva titular y saldo inicial")
    void cuentaNueva_conservaDatos() {
        assertEquals("Ana Gómez", cuenta.getTitular());
        assertEquals(100_000, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Depositar aumenta el saldo")
    void depositar_aumentaSaldo() {
        cuenta.depositar(50_000);                          // Act
        assertEquals(150_000, cuenta.getSaldo(), 0.001);   // Assert
    }

    @Test
    @DisplayName("Retirar disminuye el saldo")
    void retirar_disminuyeSaldo() {
        cuenta.retirar(30_000);
        assertEquals(70_000, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Retirar todo el saldo es válido y deja la cuenta en cero (valor límite)")
    void retirar_todoElSaldo_dejaCero() {
        cuenta.retirar(100_000);
        assertEquals(0, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Retirar más que el saldo lanza IllegalStateException y no cambia el saldo")
    void retirar_masQueElSaldo_lanzaExcepcion() {
        assertThrows(IllegalStateException.class, () -> cuenta.retirar(100_001));
        assertEquals(100_000, cuenta.getSaldo(), 0.001);
    }

    @ParameterizedTest(name = "depositar({0}) es inválido")
    @CsvSource({"0", "-1", "-5000"})
    void depositar_montoNoPositivo_lanzaExcepcion(double monto) {
        assertThrows(IllegalArgumentException.class, () -> cuenta.depositar(monto));
    }

    @ParameterizedTest(name = "retirar({0}) es inválido")
    @CsvSource({"0", "-1"})
    void retirar_montoNoPositivo_lanzaExcepcion(double monto) {
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(monto));
    }

    @ParameterizedTest(name = "retirar {0} deja saldo {1}")
    @CsvSource({"1, 99999", "50000, 50000", "99999, 1"})
    void retirar_variosMontos(double monto, double esperado) {
        cuenta.retirar(monto);
        assertEquals(esperado, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("No se puede crear una cuenta con titular vacío")
    void constructor_titularVacio_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new CuentaBancaria("  ", 0));
    }

    @Test
    @DisplayName("No se puede crear una cuenta con saldo inicial negativo")
    void constructor_saldoNegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new CuentaBancaria("Ana", -1));
    }
}
