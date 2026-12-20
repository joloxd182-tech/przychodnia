package pl.przychodnia.wizyty.stany;

import pl.przychodnia.wizyty.NiedozwolonaOperacjaException;
import pl.przychodnia.wizyty.StanWizyty;
import pl.przychodnia.wizyty.Wizyta;

import java.time.LocalDateTime;

/**
 * Wspólna klasa bazowa dla stanów wizyty.
 * <p>
 * Domyślnie każda operacja rzuca {@link NiedozwolonaOperacjaException}.
 * Konkretne stany nadpisują tylko te operacje, które są w nich dozwolone.
 */
public abstract class StanBazowy implements StanWizyty {

    /** Tworzy stan. */
    protected StanBazowy() {
    }

    @Override
    public void potwierdzPrzybycie(Wizyta wizyta) {
        throw blad("potwierdzić przybycia");
    }

    @Override
    public void zakoncz(Wizyta wizyta, String zalecenia) {
        throw blad("zakończyć");
    }

    @Override
    public void odwolaj(Wizyta wizyta, LocalDateTime teraz) {
        throw blad("odwołać");
    }

    @Override
    public void oznaczNieobecnosc(Wizyta wizyta, LocalDateTime teraz) {
        throw blad("oznaczyć nieobecności");
    }

    @Override
    public boolean czyKoncowy() {
        return false;
    }

    /**
     * Tworzy wyjątek z komunikatem o niedozwolonej operacji.
     *
     * @param operacja nazwa operacji, np. "odwołać"
     * @return wyjątek do rzucenia
     */
    protected NiedozwolonaOperacjaException blad(String operacja) {
        return new NiedozwolonaOperacjaException(
                "Nie można " + operacja + " - wizyta ma status: " + nazwa());
    }
}
