package pl.przychodnia.wizyty.stany;

import pl.przychodnia.wizyty.NiedozwolonaOperacjaException;
import pl.przychodnia.wizyty.Wizyta;

import java.time.Duration;
import java.time.LocalDateTime;

public class Zaplanowana extends StanBazowy {

    public static final Duration MIN_CZAS_NA_ODWOLANIE = Duration.ofHours(2);
    public static final Duration CZAS_NA_SPOZNIENIE = Duration.ofMinutes(15);

    @Override
    public void potwierdzPrzybycie(Wizyta wizyta) {
        wizyta.zmienStan(new PacjentPrzybyl());
    }

    @Override
    public void odwolaj(Wizyta wizyta, LocalDateTime teraz) {
        if (teraz.isAfter(wizyta.getTermin().minus(MIN_CZAS_NA_ODWOLANIE))) {
            throw new NiedozwolonaOperacjaException(
                    "Wizytę można odwołać najpóźniej 2 godziny przed terminem");
        }
        wizyta.zmienStan(new Odwolana());
    }

    @Override
    public void oznaczNieobecnosc(Wizyta wizyta, LocalDateTime teraz) {
        if (teraz.isBefore(wizyta.getTermin().plus(CZAS_NA_SPOZNIENIE))) {
            throw new NiedozwolonaOperacjaException(
                    "Nieobecność można oznaczyć dopiero 15 minut po godzinie wizyty");
        }
        wizyta.zmienStan(new Nieodbyta());
    }

    @Override
    public String nazwa() {
        return "ZAPLANOWANA";
    }
}
