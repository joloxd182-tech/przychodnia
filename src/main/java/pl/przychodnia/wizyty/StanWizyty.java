package pl.przychodnia.wizyty;

import java.time.LocalDateTime;

public interface StanWizyty {

    void potwierdzPrzybycie(Wizyta wizyta);

    void zakoncz(Wizyta wizyta, String zalecenia);

    void odwolaj(Wizyta wizyta, LocalDateTime teraz);

    void oznaczNieobecnosc(Wizyta wizyta, LocalDateTime teraz);

    String nazwa();

    boolean czyKoncowy();
}
