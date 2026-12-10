
import agjencia.klientet.Klienti;
import agjencia.klientet.KlientiStandard;
import agjencia.klientet.KlientiVIP;
import agjencia.exceptions.TeDhenatGabimException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KlientiTest {

    @Test
    public void testKrijimimeSukses() {
        assertDoesNotThrow(() -> {
            new Klienti("K1", "Filan", "Fisteku", "filan@email.com");
        });
    }

    @Test
    public void testEmailGabuarHedhException() {
        assertThrows(TeDhenatGabimException.class, () -> {
            new Klienti("K1", "Filan", "Fisteku", "email-pa-at.com");
        });
    }

    @Test
    public void testEmerZbrazetHedhException() {
        assertThrows(TeDhenatGabimException.class, () -> {
            new Klienti("K1", "", "Fisteku", "filan@email.com");
        });
    }

    @Test
    public void testKrijimiKlientitVIP() {
        assertDoesNotThrow(() -> {
            new KlientiVIP(
                    "K2",
                    "Arta",
                    "Berisha",
                    "arta@email.com"
            );
        });
    }

    @Test
    public void testKrijimiKlientitStandard() {
        assertDoesNotThrow(() -> {
            new KlientiStandard(
                    "K3",
                    "Blerim",
                    "Krasniqi",
                    "blerim@email.com"
            );
        });
    }
}
