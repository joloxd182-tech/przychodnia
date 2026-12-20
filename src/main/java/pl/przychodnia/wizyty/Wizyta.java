package pl.przychodnia.wizyty;

import pl.przychodnia.wizyty.stany.Odwolana;
import pl.przychodnia.wizyty.stany.Zaplanowana;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Wizyta pacjenta u lekarza.
 * <p>
 * Klasa jest kontekstem we wzorcu Stan. Przechowuje aktualny stan wizyty
 * i przekazuje do niego wszystkie operacje, które mogą zmienić status.
 * Nowa wizyta zawsze zaczyna w stanie {@link Zaplanowana}.
 */
public class Wizyta {

    private final long id;
    private final String pacjent;
    private final String lekarz;
    private final LocalDateTime termin;
    private StanWizyty stan;
    private String zalecenia;
    private final List<String> historia = new ArrayList<>();

    /**
     * Tworzy nową wizytę w stanie zaplanowanym.
     *
     * @param id      numer wizyty
     * @param pacjent imię i nazwisko pacjenta
     * @param lekarz  lekarz, do którego jest wizyta
     * @param termin  data i godzina wizyty
     */
    public Wizyta(long id, String pacjent, String lekarz, LocalDateTime termin) {
        this.id = id;
        this.pacjent = pacjent;
        this.lekarz = lekarz;
        this.termin = termin;
        zmienStan(new Zaplanowana());
    }

    /**
     * Potwierdza, że pacjent przyszedł do przychodni.
     *
     * @throws NiedozwolonaOperacjaException gdy wizyta nie jest zaplanowana
     */
    public void potwierdzPrzybycie() {
        stan.potwierdzPrzybycie(this);
    }

    /**
     * Kończy wizytę i zapisuje zalecenia lekarza.
     *
     * @param zalecenia zalecenia dla pacjenta, nie mogą być puste
     * @throws NiedozwolonaOperacjaException gdy pacjent nie przybył albo brak zaleceń
     */
    public void zakoncz(String zalecenia) {
        stan.zakoncz(this, zalecenia);
    }

    /**
     * Odwołuje wizytę.
     *
     * @param teraz aktualna data i godzina
     * @throws NiedozwolonaOperacjaException gdy do wizyty zostało mniej niż 2 godziny
     *                                       albo wizyta nie jest zaplanowana
     */
    public void odwolaj(LocalDateTime teraz) {
        stan.odwolaj(this, teraz);
    }

    /**
     * Oznacza, że pacjent nie przyszedł na wizytę.
     *
     * @param teraz aktualna data i godzina
     * @throws NiedozwolonaOperacjaException gdy od godziny wizyty minęło mniej niż 15 minut
     *                                       albo wizyta nie jest zaplanowana
     */
    public void oznaczNieobecnosc(LocalDateTime teraz) {
        stan.oznaczNieobecnosc(this, teraz);
    }

    /**
     * Ustawia nowy stan wizyty i dopisuje go do historii.
     * Wywoływana przez klasy stanów.
     *
     * @param nowyStan stan, na który przechodzi wizyta
     */
    public void zmienStan(StanWizyty nowyStan) {
        this.stan = nowyStan;
        historia.add(nowyStan.nazwa());
    }

    /**
     * Zapisuje zalecenia lekarza.
     *
     * @param zalecenia treść zaleceń
     */
    public void ustawZalecenia(String zalecenia) {
        this.zalecenia = zalecenia;
    }

    /**
     * Zwraca nazwę aktualnego statusu.
     *
     * @return nazwa aktualnego statusu, np. {@code ZAPLANOWANA}
     */
    public String getStatus() {
        return stan.nazwa();
    }

    /**
     * Sprawdza, czy wizyta jest w stanie końcowym (odbyta, odwołana albo nieodbyta).
     *
     * @return {@code true}, jeśli wizyta jest w stanie końcowym (odbyta, odwołana albo nieodbyta)
     */
    public boolean czyZakonczona() {
        return stan.czyKoncowy();
    }

    /**
     * Sprawdza, czy wizyta została odwołana i nie zajmuje już terminu.
     *
     * @return {@code true}, jeśli wizyta została odwołana i nie zajmuje już terminu
     */
    public boolean czyOdwolana() {
        return stan instanceof Odwolana;
    }

    /**
     * Zwraca numer wizyty.
     *
     * @return numer wizyty
     */
    public long getId() {
        return id;
    }

    /**
     * Zwraca imię i nazwisko pacjenta.
     *
     * @return imię i nazwisko pacjenta
     */
    public String getPacjent() {
        return pacjent;
    }

    /**
     * Zwraca lekarza prowadzącego wizytę.
     *
     * @return lekarz prowadzący wizytę
     */
    public String getLekarz() {
        return lekarz;
    }

    /**
     * Zwraca datę i godzinę wizyty.
     *
     * @return data i godzina wizyty
     */
    public LocalDateTime getTermin() {
        return termin;
    }

    /**
     * Zwraca zalecenia lekarza albo {@code null}, jeśli wizyta się jeszcze nie odbyła.
     *
     * @return zalecenia lekarza albo {@code null}, jeśli wizyta się jeszcze nie odbyła
     */
    public String getZalecenia() {
        return zalecenia;
    }

    /**
     * Zwraca listę kolejnych statusów wizyty.
     *
     * @return lista kolejnych statusów wizyty (kopia, której nie można zmieniać)
     */
    public List<String> getHistoria() {
        return List.copyOf(historia);
    }
}
