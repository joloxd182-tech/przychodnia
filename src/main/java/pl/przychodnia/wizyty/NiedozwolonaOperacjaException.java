package pl.przychodnia.wizyty;

/**
 * Wyjątek rzucany, gdy operacja na wizycie nie jest dozwolona w jej aktualnym stanie
 * albo łamie zasady przychodni (np. odwołanie za późno).
 */
public class NiedozwolonaOperacjaException extends RuntimeException {

    /**
     * Tworzy wyjątek z komunikatem.
     *
     * @param komunikat opis, dlaczego operacja jest niedozwolona
     */
    public NiedozwolonaOperacjaException(String komunikat) {
        super(komunikat);
    }
}
