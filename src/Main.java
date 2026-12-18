import agjencia.klientet.Klienti;
import agjencia.klientet.KlientiRepository;
import agjencia.klientet.KlientiStandard;
import java.sql.SQLException;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        KlientiRepository repo = new KlientiRepository();

        try {
            // 1. Lexon klientin me ID 1 (Arben Krasniqi) nga databaza
            Optional<Klienti> klienti1 = repo.findById(1);
            System.out.println("Gjetur nga DB: " + klienti1.orElse(null));

            // 2. Ruan një klient të ri në databazë
            Klienti iRi = new KlientiStandard("0", "Luan", "Morina", "luan.morina@email.com");
            Klienti iRuajtur = repo.save(iRi);
            System.out.println("U ruajt me sukses me ID: " + iRuajtur.getIdKlienti());

        } catch (SQLException e) {
            System.err.println("Gabim me databazen: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
