import agjencia.patterns.CmimiSezonitTeLarte;
import agjencia.patterns.CmimiSezonitTeUlet;
import agjencia.patterns.CmimiStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CmimiStrategyTestShtese {

    @Test
    void sezoniLarteLlogaritCmiminPerShumeTeNdryshme() {
        CmimiStrategy strategy = new CmimiSezonitTeLarte();

        assertEquals(130.0, strategy.llogarit(100.0), 0.01);
        assertEquals(260.0, strategy.llogarit(200.0), 0.01);
        assertEquals(65.0, strategy.llogarit(50.0), 0.01);
    }

    @Test
    void sezoniUletLlogaritCmiminPerShumeTeNdryshme() {
        CmimiStrategy strategy = new CmimiSezonitTeUlet();

        assertEquals(85.0, strategy.llogarit(100.0), 0.01);
        assertEquals(170.0, strategy.llogarit(200.0), 0.01);
        assertEquals(42.5, strategy.llogarit(50.0), 0.01);
    }

    @Test
    void sezoniLarteDheUletKaneRezultateTeNdryshme() {
        CmimiStrategy larte = new CmimiSezonitTeLarte();
        CmimiStrategy ulet = new CmimiSezonitTeUlet();

        assertNotEquals(larte.llogarit(100.0), ulet.llogarit(100.0));
    }
}
