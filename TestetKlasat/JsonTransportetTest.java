import agjencia.agjencia.JsonConverterTransportet;
import agjencia.transportet.Aeroplani;
import agjencia.transportet.Autobusi;
import agjencia.klientet.Klienti;
import agjencia.udhetimet.Udhetimi;
import agjencia.exceptions.TeDhenatGabimException;
import agjencia.exceptions.DataUdhetimitGabimException;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonTransportetTest {

    // TESTET E KONVERTIMIT JSON

    @Test
    public void testAeroplaniNeJson() {
        Aeroplani aeroplani = new Aeroplani(
                "Prishtine", "Zurich",
                LocalDateTime.now().plusDays(2), "Swiss Air"
        );

        String json = JsonConverterTransportet.neJson(aeroplani);

        assertNotNull(json);
        assertTrue(json.contains("Swiss Air"));
    }

    @Test
    public void testKthimiNgaJsonNeAeroplan() {
        Aeroplani aeroplani = new Aeroplani(
                "Prishtine", "Zurich",
                LocalDateTime.now().plusDays(2), "Swiss Air"
        );

        String json = JsonConverterTransportet.neJson(aeroplani);

        Aeroplani rezultati = JsonConverterTransportet.ngaJson(
                json, Aeroplani.class
        );

        assertEquals("Swiss Air", rezultati.getKompaniaFluturimit());
    }

    @Test
    public void testAutobusiNeJson() {
        Autobusi autobusi = new Autobusi(
                "Prishtine", "Tirane",
                LocalDateTime.now().plusDays(2), 50
        );

        String json = JsonConverterTransportet.neJson(autobusi);

        assertNotNull(json);
        assertTrue(json.contains("50"));
    }

    @Test
    public void testKthimiNgaJsonNeAutobus() {
        Autobusi autobusi = new Autobusi(
                "Prishtine", "Tirane",
                LocalDateTime.now().plusDays(2), 50
        );

        String json = JsonConverterTransportet.neJson(autobusi);

        Autobusi rezultati = JsonConverterTransportet.ngaJson(
                json, Autobusi.class
        );

        assertEquals(50, rezultati.getNumriUleseve());
    }

    // TESTET E JSON-it TE PAVLEFSHEM

    @Test
    public void testJsonBosh() {
        assertThrows(DateTimeParseException.class, () ->
                JsonConverterTransportet.ngaJson("", Aeroplani.class)
        );
    }

    @Test
    public void testJsonMeDateTeGabuar() {
        String json = """
                {
                    "nisja": "Prishtine",
                    "destinacioni": "Zurich",
                    "orariNisjes": "data-gabim",
                    "kompaniaFluturimit": "Swiss Air"
                }
                """;

        assertThrows(DateTimeParseException.class, () ->
                JsonConverterTransportet.ngaJson(json, Aeroplani.class)
        );
    }

    @Test
    public void testKlaseTransportiEPanohur() {
        String json = """
                {
                    "nisja": "Prishtine",
                    "destinacioni": "Zurich",
                    "orariNisjes": "2027-01-10T10:00:00"
                }
                """;

        assertThrows(IllegalArgumentException.class, () ->
                JsonConverterTransportet.ngaJson(json, String.class)
        );
    }

    // TESTET E VALIDIMIT

    @Test
    public void testEmailiIPavlefshem() {
        assertThrows(TeDhenatGabimException.class, () ->
                new Klienti("1", "Ana", "Krasniqi", "emailgabim")
        );
    }

    @Test
    public void testDataEUdhetimitNeTeKaluaren() {
        assertThrows(DataUdhetimitGabimException.class, () ->
                new Udhetimi(
                        "U1",
                        "Paris",
                        LocalDate.now().minusDays(1),
                        100,
                        2,
                        null,
                        null
                ) {
                    @Override
                    public double llogaritCmiminTotal() {
                        return 100;
                    }
                }
        );
    }
}