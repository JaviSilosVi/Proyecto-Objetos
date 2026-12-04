import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaypalTest {

    @Test
    public void testProcesarPago_CaminoFeliz() {
        Paypal paypal = new Paypal("usuario@ejemplo.com");
        assertTrue(paypal.procesarPago(250.0));
    }

    @Test
    public void testProcesarPago_CaminoTriste() {
        Paypal paypal = new Paypal("usuario@ejemplo.com");
        assertFalse(paypal.procesarPago(0.0));
    }
}
