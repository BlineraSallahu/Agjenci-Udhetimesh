import agjencia.klientet.Klienti;
import agjencia.klientet.KlientiRepository;

import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class KlientiRepositoryTest {

    // Kontrollon nese klienti ruhet ne databaze dhe merr nje ID.
    @Test
    public void testRuajtjaKlientit() throws SQLException {

        Klienti klienti = new Klienti(
                "0",
                "Arta",
                "Berisha",
                "arta.ruajtja" + System.currentTimeMillis() + "@email.com"
        );

        KlientiRepository repository = new KlientiRepository();

        Klienti klientiRuajtur = repository.save(klienti);

        assertNotNull(klientiRuajtur.getIdKlienti(),
                "Klienti duhet te marre ID pas ruajtjes.");

        assertFalse(klientiRuajtur.getIdKlienti().isEmpty(),
                "ID nuk duhet te jete e zbrazet.");
    }

    // Kontrollon leximin e klientit sipas ID-se dhe saktesine e te dhenave te tij.
    @Test
    public void testLeximiKlientit() throws SQLException {

        String email = "arta.lexim" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Arta",
                "Berisha",
                email
        );

        KlientiRepository repository = new KlientiRepository();

        // Ruajme klientin ne databaze
        Klienti klientiRuajtur = repository.save(klienti);

        // Marrim ID-ne e klientit te ruajtur
        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        // Kerkojme klientin sipas ID-se
        java.util.Optional<Klienti> rezultati = repository.findById(id);

        // Kontrollojme nese klienti u gjet
        assertTrue(rezultati.isPresent());

        // Kontrollojme te dhenat e klientit
        Klienti klientiLexuar = rezultati.get();

        assertEquals("Arta", klientiLexuar.getEmri());
        assertEquals("Berisha", klientiLexuar.getMbiemri());
        assertEquals(email, klientiLexuar.getEmail());
    }

    // Kontrollon nese metoda kthen rezultat bosh kur klienti nuk ekziston.
    @Test
    public void testKlientiNukEkziston() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        java.util.Optional<Klienti> rezultati =
                repository.findById(-999999);

        assertFalse(rezultati.isPresent());
    }

    // Kontrollon nese dy kliente te ruajtur marrin ID te ndryshme.
    @Test
    public void testDyKlienteMeIDTeNdryshme() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        Klienti klienti1 = new Klienti(
                "0",
                "Arta",
                "Berisha",
                "arta1" + System.currentTimeMillis() + "@email.com"
        );

        Klienti klienti2 = new Klienti(
                "0",
                "Blerina",
                "Krasniqi",
                "blerina2" + System.currentTimeMillis() + "@email.com"
        );

        Klienti ruajtur1 = repository.save(klienti1);
        Klienti ruajtur2 = repository.save(klienti2);

        assertNotEquals(
                ruajtur1.getIdKlienti(),
                ruajtur2.getIdKlienti(),
                "Dy klientet duhet te kene ID te ndryshme."
        );
    }

    // Kontrollon nese ID-ja e klientit mbetet e njejte pas leximit nga databaza.
    @Test
    public void testIDeKlientitPasLeximit() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        Klienti klienti = new Klienti(
                "0",
                "Drita",
                "Hoxha",
                "drita" + System.currentTimeMillis() + "@email.com"
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> rezultati = repository.findById(id);

        assertTrue(rezultati.isPresent());

        assertEquals(
                klientiRuajtur.getIdKlienti(),
                rezultati.get().getIdKlienti(),
                "ID duhet te jete e njejte pas leximit."
        );
    }

    // Kontrollon nese emaili ruhet dhe lexohet sakte nga databaza.
    @Test
    public void testEmailiPasLeximit() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email = "testemail" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Elira",
                "Gashi",
                email
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> rezultati = repository.findById(id);

        assertTrue(rezultati.isPresent());

        assertEquals(
                email,
                rezultati.get().getEmail(),
                "Emaili duhet te jete i njejte pas leximit."
        );
    }

    // Kontrollon nese emri i klientit lexohet sakte nga databaza.
    @Test
    public void testEmriPasLeximit() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email = "emritest" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Arbnora",
                "Hoxha",
                email
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> rezultati = repository.findById(id);

        assertTrue(rezultati.isPresent());

        assertEquals(
                "Arbnora",
                rezultati.get().getEmri(),
                "Emri duhet te jete i njejte pas leximit."
        );
    }

    // Kontrollon nese mbiemri i klientit lexohet sakte nga databaza.
    @Test
    public void testMbiemriPasLeximit() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email = "mbiemri" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Arta",
                "Krasniqi",
                email
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> rezultati = repository.findById(id);

        assertTrue(rezultati.isPresent());

        assertEquals(
                "Krasniqi",
                rezultati.get().getMbiemri(),
                "Mbiemri duhet te jete i njejte pas leximit."
        );
    }

    // Kontrollon nese i njejti klient mund te lexohet disa here me te njejtat te dhena.
    @Test
    public void testLeximiDisaHere() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email = "leximdisa" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Blerina",
                "Gashi",
                email
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> leximiPare = repository.findById(id);
        java.util.Optional<Klienti> leximiDyte = repository.findById(id);

        assertTrue(leximiPare.isPresent());
        assertTrue(leximiDyte.isPresent());

        assertEquals(
                leximiPare.get().getEmail(),
                leximiDyte.get().getEmail(),
                "Emaili duhet te jete i njejte ne te dy leximet."
        );
    }

    // Kontrollon ruajtjen e dy klienteve me te dhena dhe email adresa te ndryshme.
    @Test
    public void testRuajtjaKlienteveMeTeDhenaTeNdryshme() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email1 = "klienti1" + System.currentTimeMillis() + "@email.com";
        String email2 = "klienti2" + System.currentTimeMillis() + "@email.com";

        Klienti klienti1 = new Klienti(
                "0", "Arta", "Berisha", email1
        );

        Klienti klienti2 = new Klienti(
                "0", "Drita", "Hoxha", email2
        );

        Klienti ruajtur1 = repository.save(klienti1);
        Klienti ruajtur2 = repository.save(klienti2);

        assertNotEquals(
                ruajtur1.getIdKlienti(),
                ruajtur2.getIdKlienti()
        );

        assertNotEquals(
                ruajtur1.getEmail(),
                ruajtur2.getEmail()
        );
    }

    // Kontrollon nese emri, mbiemri dhe emaili ruhen dhe lexohen sakte.
    @Test
    public void testTeDhenatPasRuajtjesDheLeximit() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        String email = "kontrolli" + System.currentTimeMillis() + "@email.com";

        Klienti klienti = new Klienti(
                "0",
                "Elira",
                "Krasniqi",
                email
        );

        Klienti klientiRuajtur = repository.save(klienti);

        int id = Integer.parseInt(klientiRuajtur.getIdKlienti());

        java.util.Optional<Klienti> rezultati = repository.findById(id);

        assertTrue(rezultati.isPresent());

        Klienti klientiLexuar = rezultati.get();

        assertAll(
                () -> assertEquals("Elira", klientiLexuar.getEmri()),
                () -> assertEquals("Krasniqi", klientiLexuar.getMbiemri()),
                () -> assertEquals(email, klientiLexuar.getEmail())
        );
    }

    // Kontrollon nese kerkimi me ID zero kthen rezultat bosh.
    @Test
    public void testKlientiMeIDZeroNukEkziston() throws SQLException {

        KlientiRepository repository = new KlientiRepository();

        java.util.Optional<Klienti> rezultati =
                repository.findById(0);

        assertFalse(
                rezultati.isPresent(),
                "Nuk duhet te ekzistoje klient me ID zero."
        );
    }
}