package pl.przychodnia.funkcjonalne;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.przychodnia.rezerwacje.Powiadamiacz;
import pl.przychodnia.rezerwacje.RepozytoriumWizytWPamieci;
import pl.przychodnia.rezerwacje.RezerwacjaNiemozliwaException;
import pl.przychodnia.rezerwacje.SerwisRezerwacji;
import pl.przychodnia.wizyty.Wizyta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy funkcjonalne przypadku użycia UC-03 "Umów wizytę" (opis w docs/04-przypadki-uzycia.md).
 * Sprawdzają cały scenariusz na prawdziwych klasach, zamiast bazy jest repozytorium w pamięci,
 * a zamiast bramki SMS atrapa, która zapamiętuje wysłane wiadomości.
 */
class UmowWizyteTest {

    private static final LocalDateTime TERAZ = LocalDateTime.of(2027, 1, 10, 9, 0);
    private static final LocalDateTime TERMIN = LocalDateTime.of(2027, 1, 15, 10, 0);

    private PowiadamiaczTestowy powiadamiacz;
    private RepozytoriumWizytWPamieci repozytorium;
    private SerwisRezerwacji serwis;

    @BeforeEach
    void przygotuj() {
        powiadamiacz = new PowiadamiaczTestowy();
        repozytorium = new RepozytoriumWizytWPamieci();
        serwis = new SerwisRezerwacji(repozytorium, powiadamiacz);
    }

    @Test
    @DisplayName("UC-03 scenariusz główny: pacjent umawia wizytę i dostaje potwierdzenie")
    void pacjentUmawiaWizyteIDostajePotwierdzenie() {
        // arrange - pusty grafik, termin wolny

        // act
        Wizyta wizyta = serwis.umowWizyte("Jan Kowalski", "dr Nowak", TERMIN, TERAZ);

        // assert
        assertEquals("ZAPLANOWANA", wizyta.getStatus());
        assertTrue(repozytorium.znajdz(wizyta.getId()).isPresent());
        assertFalse(serwis.czyTerminWolny("dr Nowak", TERMIN));
        assertEquals(1, powiadamiacz.wiadomosci.size());
        assertTrue(powiadamiacz.wiadomosci.get(0).startsWith("Jan Kowalski: Potwierdzenie wizyty: dr Nowak, 15.01.2027 10:00"));
    }

    @Test
    @DisplayName("UC-03 scenariusz 6a: ktoś zajął termin - druga osoba dostaje błąd")
    void zajetyTerminNieMozeBycZarezerwowanyDrugiRaz() {
        // arrange
        serwis.umowWizyte("Jan Kowalski", "dr Nowak", TERMIN, TERAZ);

        // act
        RezerwacjaNiemozliwaException wyjatek = assertThrows(RezerwacjaNiemozliwaException.class,
                () -> serwis.umowWizyte("Anna Wiśniewska", "dr Nowak", TERMIN, TERAZ));

        // assert
        assertTrue(wyjatek.getMessage().contains("zajęty"));
        assertEquals(1, repozytorium.wizytyLekarza("dr Nowak").size());
        assertEquals(1, powiadamiacz.wiadomosci.size());
    }

    @Test
    @DisplayName("UC-03 scenariusz 5a: pacjent nie może mieć dwóch wizyt u tego samego lekarza")
    void pacjentNieMozeMiecDwochWizytUTegoSamegoLekarza() {
        // arrange
        serwis.umowWizyte("Jan Kowalski", "dr Nowak", TERMIN, TERAZ);

        // act + assert
        assertThrows(RezerwacjaNiemozliwaException.class,
                () -> serwis.umowWizyte("Jan Kowalski", "dr Nowak", TERMIN.plusDays(1), TERAZ));
    }

    @Test
    @DisplayName("Nie można umówić wizyty w przeszłości")
    void niemoznaUmowicWizytyWPrzeszlosci() {
        // arrange
        LocalDateTime wczoraj = TERAZ.minusDays(1);

        // act + assert
        assertThrows(RezerwacjaNiemozliwaException.class,
                () -> serwis.umowWizyte("Jan Kowalski", "dr Nowak", wczoraj, TERAZ));
        assertTrue(powiadamiacz.wiadomosci.isEmpty());
    }

    @Test
    @DisplayName("Po odwołaniu wizyty termin znowu jest wolny dla innego pacjenta")
    void poOdwolaniuTerminJestWolny() {
        // arrange
        Wizyta pierwsza = serwis.umowWizyte("Jan Kowalski", "dr Nowak", TERMIN, TERAZ);

        // act
        serwis.odwolajWizyte(pierwsza.getId(), TERAZ);
        Wizyta druga = serwis.umowWizyte("Anna Wiśniewska", "dr Nowak", TERMIN, TERAZ);

        // assert
        assertEquals("ODWOLANA", pierwsza.getStatus());
        assertEquals("ZAPLANOWANA", druga.getStatus());
        assertEquals(3, powiadamiacz.wiadomosci.size());
    }

    @Test
    @DisplayName("Odwołanie nieistniejącej wizyty rzuca wyjątek")
    void odwolanieNieistniejacejWizytyRzucaWyjatek() {
        // arrange - pusta przychodnia

        // act + assert
        assertThrows(RezerwacjaNiemozliwaException.class, () -> serwis.odwolajWizyte(99, TERAZ));
    }

    private static class PowiadamiaczTestowy implements Powiadamiacz {
        private final List<String> wiadomosci = new ArrayList<>();

        @Override
        public void wyslij(String pacjent, String tresc) {
            wiadomosci.add(pacjent + ": " + tresc);
        }
    }
}
