package pl.przychodnia.rezerwacje;

import pl.przychodnia.wizyty.Wizyta;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Umawianie i odwoływanie wizyt (przypadki użycia UC-03 i UC-06).
 * <p>
 * Pilnuje, żeby termin był w przyszłości i był wolny, oraz żeby pacjent
 * nie miał dwóch zaplanowanych wizyt u tego samego lekarza.
 * Po każdej zmianie wysyła powiadomienie do pacjenta.
 */
public class SerwisRezerwacji {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final RepozytoriumWizyt repozytorium;
    private final Powiadamiacz powiadamiacz;

    /**
     * Tworzy serwis rezerwacji.
     *
     * @param repozytorium miejsce przechowywania wizyt
     * @param powiadamiacz usługa wysyłania powiadomień
     */
    public SerwisRezerwacji(RepozytoriumWizyt repozytorium, Powiadamiacz powiadamiacz) {
        this.repozytorium = repozytorium;
        this.powiadamiacz = powiadamiacz;
    }

    /**
     * Umawia nową wizytę i wysyła pacjentowi potwierdzenie.
     *
     * @param pacjent pacjent
     * @param lekarz  lekarz
     * @param termin  wybrany termin
     * @param teraz   aktualna data i godzina
     * @return utworzona wizyta w stanie zaplanowanym
     * @throws RezerwacjaNiemozliwaException gdy termin minął, jest zajęty
     *                                       albo pacjent ma już wizytę u tego lekarza
     */
    public Wizyta umowWizyte(String pacjent, String lekarz, LocalDateTime termin, LocalDateTime teraz) {
        if (!termin.isAfter(teraz)) {
            throw new RezerwacjaNiemozliwaException("Nie można umówić wizyty w przeszłości");
        }
        if (!czyTerminWolny(lekarz, termin)) {
            throw new RezerwacjaNiemozliwaException("Termin " + termin.format(FORMAT) + " jest już zajęty");
        }
        if (maZaplanowanaWizyte(pacjent, lekarz)) {
            throw new RezerwacjaNiemozliwaException("Pacjent ma już zaplanowaną wizytę u tego lekarza");
        }

        Wizyta wizyta = new Wizyta(repozytorium.nastepneId(), pacjent, lekarz, termin);
        repozytorium.zapisz(wizyta);
        powiadamiacz.wyslij(pacjent, "Potwierdzenie wizyty: " + lekarz + ", " + termin.format(FORMAT));
        return wizyta;
    }

    /**
     * Odwołuje wizytę i wysyła pacjentowi informację. Termin staje się wolny.
     *
     * @param idWizyty numer wizyty
     * @param teraz    aktualna data i godzina
     * @throws RezerwacjaNiemozliwaException gdy wizyta o takim numerze nie istnieje
     * @throws pl.przychodnia.wizyty.NiedozwolonaOperacjaException gdy wizyty nie można już odwołać
     */
    public void odwolajWizyte(long idWizyty, LocalDateTime teraz) {
        Wizyta wizyta = repozytorium.znajdz(idWizyty)
                .orElseThrow(() -> new RezerwacjaNiemozliwaException("Nie ma wizyty o numerze " + idWizyty));
        wizyta.odwolaj(teraz);
        repozytorium.zapisz(wizyta);
        powiadamiacz.wyslij(wizyta.getPacjent(),
                "Wizyta " + wizyta.getTermin().format(FORMAT) + " została odwołana");
    }

    /**
     * Sprawdza, czy lekarz ma wolny termin. Odwołane wizyty nie zajmują terminu.
     *
     * @param lekarz lekarz
     * @param termin sprawdzany termin
     * @return {@code true}, jeśli termin jest wolny
     */
    public boolean czyTerminWolny(String lekarz, LocalDateTime termin) {
        for (Wizyta w : repozytorium.wizytyLekarza(lekarz)) {
            if (w.getTermin().equals(termin) && !w.czyOdwolana()) {
                return false;
            }
        }
        return true;
    }

    private boolean maZaplanowanaWizyte(String pacjent, String lekarz) {
        for (Wizyta w : repozytorium.wizytyLekarza(lekarz)) {
            if (w.getPacjent().equals(pacjent) && !w.czyZakonczona()) {
                return true;
            }
        }
        return false;
    }
}
