package pl.przychodnia.wizyty;

import java.time.LocalDateTime;

/**
 * Stan wizyty we wzorcu Stan.
 * <p>
 * Każda implementacja decyduje, które operacje są w danym stanie dozwolone
 * i na jaki stan przechodzi wizyta.
 */
public interface StanWizyty {

    /**
     * Obsługuje potwierdzenie przybycia pacjenta.
     *
     * @param wizyta wizyta, której dotyczy operacja
     */
    void potwierdzPrzybycie(Wizyta wizyta);

    /**
     * Obsługuje zakończenie wizyty.
     *
     * @param wizyta    wizyta, której dotyczy operacja
     * @param zalecenia zalecenia lekarza
     */
    void zakoncz(Wizyta wizyta, String zalecenia);

    /**
     * Obsługuje odwołanie wizyty.
     *
     * @param wizyta wizyta, której dotyczy operacja
     * @param teraz  aktualna data i godzina
     */
    void odwolaj(Wizyta wizyta, LocalDateTime teraz);

    /**
     * Obsługuje oznaczenie nieobecności pacjenta.
     *
     * @param wizyta wizyta, której dotyczy operacja
     * @param teraz  aktualna data i godzina
     */
    void oznaczNieobecnosc(Wizyta wizyta, LocalDateTime teraz);

    /**
     * Zwraca nazwę stanu.
     *
     * @return nazwa stanu, np. {@code ODBYTA}
     */
    String nazwa();

    /**
     * Sprawdza, czy z tego stanu nie można już przejść do innego.
     *
     * @return {@code true}, jeśli z tego stanu nie można już przejść do innego
     */
    boolean czyKoncowy();
}
