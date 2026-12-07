package pl.przychodnia.wizyty.stany;

import pl.przychodnia.wizyty.NiedozwolonaOperacjaException;
import pl.przychodnia.wizyty.Wizyta;

public class PacjentPrzybyl extends StanBazowy {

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
