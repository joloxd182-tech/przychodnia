package pl.przychodnia.rezerwacje;

/**
 * Wyjątek rzucany, gdy nie można zarezerwować albo odwołać wizyty,
 * np. termin jest zajęty albo wizyta nie istnieje.
 */
public class RezerwacjaNiemozliwaException extends RuntimeException {

    /**
     * Tworzy wyjątek z komunikatem.
     *
     * @param komunikat powód, dla którego rezerwacja się nie udała
     */
    public RezerwacjaNiemozliwaException(String komunikat) {
        super(komunikat);
    }
}
