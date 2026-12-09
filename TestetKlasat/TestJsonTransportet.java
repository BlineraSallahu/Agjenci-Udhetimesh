

import agjencia.JsonConverterTransportet;
import agjencia.transportet.Aeroplani;
import agjencia.transportet.Autobusi;
import java.time.LocalDateTime;

public class TestJsonTransportet {
    public static void main(String[] args) {
        LocalDateTime orari = LocalDateTime.now().plusDays(2);

        // 1. Testimi për Aeroplanin (Objekt <-> JSON)
        Aeroplani aeroplani1 = new Aeroplani("Prishtinë", "Zürich", orari, "Swiss Air");
        String aeroplaniJson = JsonConverterTransportet.neJson(aeroplani1);
        System.out.println("=== AEROPLANI NË JSON ===");
        System.out.println(aeroplaniJson);

        Aeroplani aeroplani2 = JsonConverterTransportet.ngaJson(aeroplaniJson, Aeroplani.class);
        System.out.println("U kthye nga JSON -> Kompania: " + aeroplani2.getKompaniaFluturimit() + "\n");

        // 2. Testimi për Autobusin (Objekt <-> JSON)
        Autobusi autobusi1 = new Autobusi("Prishtinë", "Tiranë", orari, 50);
        String autobusiJson = JsonConverterTransportet.neJson(autobusi1);
        System.out.println("=== AUTOBUSI NË JSON ===");
        System.out.println(autobusiJson);

        Autobusi autobusi2 = JsonConverterTransportet.ngaJson(autobusiJson, Autobusi.class);
        System.out.println("U kthye nga JSON -> Numri i ulëseve: " + autobusi2.getNumriUleseve());
    }
}

