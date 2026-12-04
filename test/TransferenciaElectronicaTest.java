import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TransferenciaElectronicaTest {

    @Test
    public void testProcesarPago_CaminoFeliz() {
        TransferenciaElectronica trans = new TransferenciaElectronica("012345678901234567");
        assertTrue(trans.procesarPago(180.0));
    }

    @Test
    public void testProcesarPago_CaminoTriste() {
        TransferenciaElectronica trans = new TransferenciaElectronica("012345678901234567");
        assertFalse(trans.procesarPago(-10.0));
    }
}
