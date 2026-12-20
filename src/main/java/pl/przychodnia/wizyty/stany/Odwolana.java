package pl.przychodnia.wizyty.stany;

/**
 * Wizyta została odwołana. Stan końcowy, termin jest znowu wolny.
 */
public class Odwolana extends StanBazowy {

    /** Tworzy stan. */
    public Odwolana() {
    }

    @Override
    public String nazwa() {
        return "ODWOLANA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
