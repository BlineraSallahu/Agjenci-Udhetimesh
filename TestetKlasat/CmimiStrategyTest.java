import agjencia.patterns.CmimiSezonitTeLarte;
import agjencia.patterns.CmimiSezonitTeUlet;
import agjencia.patterns.CmimiStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CmimiStrategyTest {

    @Test
    void sezoniLarteERritCmiminPer30Perqind() {
        CmimiStrategy strategy = new CmimiSezonitTeLarte();
        assertEquals(130.0, strategy.llogarit(100.0), 0.01);
    }

    @Test
    void sezoniUletEUlCmiminPer15Perqind() {
        CmimiStrategy strategy = new CmimiSezonitTeUlet();
        assertEquals(85.0, strategy.llogarit(100.0), 0.01);
    }
}