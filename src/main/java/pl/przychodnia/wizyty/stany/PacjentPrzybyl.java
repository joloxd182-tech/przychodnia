package pl.przychodnia.wizyty.stany;

import pl.przychodnia.wizyty.NiedozwolonaOperacjaException;
import pl.przychodnia.wizyty.Wizyta;

/**
 * Pacjent jest w przychodni i czeka na wizytę.
 * <p>
 * Jedyna dozwolona operacja to zakończenie wizyty, które przenosi ją do stanu {@link Odbyta}.
 */
public class PacjentPrzybyl extends StanBazowy {

    /** Tworzy stan. */
    public PacjentPrzybyl() {
    }

    @Override
    public void zakoncz(Wizyta wizyta, String zalecenia) {
        if (zalecenia == null || zalecenia.isBlank()) {
            throw new NiedozwolonaOperacjaException("Nie można zakończyć wizyty bez zaleceń");
        }
        wizyta.ustawZalecenia(zalecenia);
        wizyta.zmienStan(new Odbyta());
    }

    @Override
    public String nazwa() {
        return "PACJENT_PRZYBYL";
    }
}
