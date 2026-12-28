package agjencia.udhetimet;

import agjencia.hotelet.Hoteli;
import agjencia.transportet.Transporti;
import agjencia.exceptions.DataUdhetimitGabimException;

import java.time.LocalDate;

// Klasa abstrakte qe perfaqeson nje udhetim ne agjenci
public abstract class Udhetimi {

    protected String idUdhetimi;
    protected String destinacioni;
    protected LocalDate dataNisjes;
    protected double cmimi;
    protected int maxPersona;

    protected Hoteli hoteli;
    protected Transporti transporti;

    public Udhetimi(String idUdhetimi, String destinacioni, LocalDate dataNisjes,
                    double cmimi, int maxPersona, Hoteli hoteli, Transporti transporti) {

        validoId(idUdhetimi);
        validoDestinacionin(destinacioni);
        validoDaten(dataNisjes);
        validoCmimin(cmimi);
        validoNumrinPersonave(maxPersona);
        validoHotelin(hoteli);
        validoTransportin(transporti);

        this.idUdhetimi = idUdhetimi;
        this.destinacioni = destinacioni;
        this.dataNisjes = dataNisjes;
        this.cmimi = cmimi;
        this.maxPersona = maxPersona;
        this.hoteli = hoteli;
        this.transporti = transporti;
    }

    private void validoId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID nuk mund te jete e zbrazet.");
        }
    }

    private void validoDestinacionin(String destinacioni) {
        if (destinacioni == null || destinacioni.trim().isEmpty()) {
            throw new IllegalArgumentException("Destinacioni nuk mund te jete i zbrazet.");
        }
    }

    private void validoDaten(LocalDate data) {
        if (data == null || data.isBefore(LocalDate.now())) {
            throw new DataUdhetimitGabimException("Data nuk mund te jete ne te kaluaren.");
        }
    }

    private void validoCmimin(double cmimi) {
        if (cmimi <= 0) {
            throw new IllegalArgumentException("Cmimi duhet te jete mbi 0.");
        }
    }

    private void validoNumrinPersonave(int maxPersona) {
        if (maxPersona <= 0) {
            throw new IllegalArgumentException("Numri i personave duhet te jete mbi 0.");
        }
    }

    private void validoHotelin(Hoteli hoteli) {
        if (hoteli == null) {
            throw new IllegalArgumentException("Duhet te caktohet nje hotel.");
        }
    }

    private void validoTransportin(Transporti transporti) {
        if (transporti == null) {
            throw new IllegalArgumentException("Duhet te caktohet transporti.");
        }
    }

    public abstract double llogaritCmiminTotal();

    public String getIdUdhetimi() {
        return idUdhetimi;
    }

    public String getDestinacioni() {
        return destinacioni;
    }

    public LocalDate getDataNisjes() {
        return dataNisjes;
    }

    public double getCmimi() {
        return cmimi;
    }

    public int getMaxPersona() {
        return maxPersona;
    }

    public Hoteli getHoteli() {
        return hoteli;
    }

    public Transporti getTransporti() {
        return transporti;
    }
}
