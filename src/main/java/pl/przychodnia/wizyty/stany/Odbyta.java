package pl.przychodnia.wizyty.stany;

/**
 * Wizyta się odbyła. Stan końcowy.
 */
public class Odbyta extends StanBazowy {

    /** Tworzy stan. */
    public Odbyta() {
    }

    @Override
    public String nazwa() {
        return "ODBYTA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
