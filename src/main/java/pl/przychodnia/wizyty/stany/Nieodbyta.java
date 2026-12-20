package pl.przychodnia.wizyty.stany;

/**
 * Pacjent nie przyszedł na wizytę. Stan końcowy.
 */
public class Nieodbyta extends StanBazowy {

    /** Tworzy stan. */
    public Nieodbyta() {
    }

    @Override
    public String nazwa() {
        return "NIEODBYTA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
