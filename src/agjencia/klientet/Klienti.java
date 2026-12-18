package agjencia.klientet;

import agjencia.exceptions.TeDhenatGabimException;

public class Klienti {
    // Atributet private per enkapsulimin e te dhenave
    private String idKlienti;
    private String emri;
    private String mbiemri;
    private String email;

    // Konstruktori me validim
    public Klienti(String idKlienti, String emri, String mbiemri, String email) {

        if (idKlienti == null || idKlienti.trim().isEmpty())
            throw new TeDhenatGabimException("ID nuk mund te jete e zbrazet.");

        if (emri == null || emri.trim().isEmpty())
            throw new TeDhenatGabimException("Emri nuk mund te jete i zbrazet.");

        if (mbiemri == null || mbiemri.trim().isEmpty())
            throw new TeDhenatGabimException("Mbiemri nuk mund te jete i zbrazet.");

        if (email == null || !email.contains("@"))
            throw new TeDhenatGabimException("Email-i nuk eshte valid.");

        this.idKlienti = idKlienti;
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.email = email;
    }

    public String getIdKlienti() {
        return idKlienti;
    }

    public void setIdKlienti(String idKlienti) {
        this.idKlienti = idKlienti;
    }

    public String getEmri() {
        return emri;
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Klienti{" +
                "idKlienti='" + idKlienti + '\'' +
                ", emri='" + emri + '\'' +
                ", mbiemri='" + mbiemri + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

