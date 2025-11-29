import Assignment4.example.TempConvProgram;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TempConvProgramTest {

    private static final double DELTA = 0.001;

    @Test
    void testConvertCelsiusToFahrenheit_FreezingPoint() {
        double result = TempConvProgram.convertCelsiusToFahrenheit(0.0);
        assertEquals(32.0, result, DELTA);
    }

    @Test
    void testConvertCelsiusToFahrenheit_BoilingPoint() {
        double result = TempConvProgram.convertCelsiusToFahrenheit(100.0);
        assertEquals(212.0, result, DELTA);
    }

    @Test
    void testConvertFahrenheitToCelsius_FreezingPoint() {
        double result = TempConvProgram.convertFahrenheitToCelsius(32.0);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void testConvertCelsiusToKelvin_ZeroCelsius() {
        double result = TempConvProgram.convertCelsiusToKelvin(0.0);
        assertEquals(273.15, result, DELTA);
    }
}
