package agjencia.agjencia;

import agjencia.transportet.Aeroplani;
import agjencia.transportet.Autobusi;
import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonConverterTransportet {

    public static String neJson(Object obj) {
        if (obj instanceof Aeroplani a) {
            return "{\n" +
                    "  \"llojiTransportit\": \"" + a.getLlojiTransportit() + "\",\n" +
                    "  \"nisja\": \"" + a.getNisja() + "\",\n" +
                    "  \"destinacioni\": \"" + a.getDestinacioni() + "\",\n" +
                    "  \"orariNisjes\": \"" + a.getOrariNisjes() + "\",\n" +
                    "  \"kompaniaFluturimit\": \"" + a.getKompaniaFluturimit() + "\"\n" +
                    "}";
        } else if (obj instanceof Autobusi b) {
            return "{\n" +
                    "  \"llojiTransportit\": \"" + b.getLlojiTransportit() + "\",\n" +
                    "  \"nisja\": \"" + b.getNisja() + "\",\n" +
                    "  \"destinacioni\": \"" + b.getDestinacioni() + "\",\n" +
                    "  \"orariNisjes\": \"" + b.getOrariNisjes() + "\",\n" +
                    "  \"numriUleseve\": " + b.getNumriUleseve() + "\n" +
                    "}";
        }
        throw new IllegalArgumentException("Tip i panjohur transporti për konvertim në JSON.");
    }

    public static <T> T ngaJson(String json, Class<T> klasa) {
        String nisja = nxirrVlerenString(json, "nisja");
        String destinacioni = nxirrVlerenString(json, "destinacioni");
        LocalDateTime orari = LocalDateTime.parse(nxirrVlerenString(json, "orariNisjes"));

        if (klasa == Aeroplani.class) {
            String kompania = nxirrVlerenString(json, "kompaniaFluturimit");
            return klasa.cast(new Aeroplani(nisja, destinacioni, orari, kompania));
        } else if (klasa == Autobusi.class) {
            int uleset = nxirrVlerenInt(json, "numriUleseve");
            return klasa.cast(new Autobusi(nisja, destinacioni, orari, uleset));
        }
        throw new IllegalArgumentException("Tip i panjohur klase: " + klasa.getName());
    }

    private static String nxirrVlerenString(String json, String celesi) {
        Pattern p = Pattern.compile("\"" + celesi + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher m = p.matcher(json);
        return m.find() ? m.group(1) : "";
    }

    private static int nxirrVlerenInt(String json, String celesi) {
        Pattern p = Pattern.compile("\"" + celesi + "\"\\s*:\\s*(\\d+)");
        Matcher m = p.matcher(json);
        return m.find() ? Integer.parseInt(m.group(1)) : 0;
    }
}