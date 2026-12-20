package pl.przychodnia.wizyty;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WizytaTest {

    private static final LocalDateTime TERMIN = LocalDateTime.of(2027, 1, 15, 10, 0);

    private Wizyta wizyta;

    @BeforeEach
    void przygotuj() {
        wizyta = new Wizyta(1, "Jan Kowalski", "dr Nowak", TERMIN);
    }

    @Test
    @DisplayName("Nowa wizyta ma status ZAPLANOWANA")
    void nowaWizytaJestZaplanowana() {
        // arrange - wizyta z @BeforeEach

        // act
        String status = wizyta.getStatus();

        // assert
        assertEquals("ZAPLANOWANA", status);
        assertFalse(wizyta.czyZakonczona());
    }

    @Test
    @DisplayName("Potwierdzenie przybycia zmienia status na PACJENT_PRZYBYL")
    void potwierdzeniePrzybyciaZmieniaStatus() {
        // arrange - wizyta zaplanowana

        // act
        wizyta.potwierdzPrzybycie();

        // assert
        assertEquals("PACJENT_PRZYBYL", wizyta.getStatus());
    }

    @Test
    @DisplayName("Zakończenie wizyty z zaleceniami ustawia ODBYTA i zapisuje zalecenia")
    void zakonczenieZZaleceniamiUstawiaOdbyta() {
        // arrange
        wizyta.potwierdzPrzybycie();

        // act
        wizyta.zakoncz("Kontrola za tydzień");

        // assert
        assertEquals("ODBYTA", wizyta.getStatus());
        assertEquals("Kontrola za tydzień", wizyta.getZalecenia());
        assertTrue(wizyta.czyZakonczona());
    }

    @Test
    @DisplayName("Nie można zakończyć wizyty bez zaleceń")
    void zakonczenieBezZalecenRzucaWyjatek() {
        // arrange
        wizyta.potwierdzPrzybycie();

        // act + assert
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.zakoncz("   "));
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.zakoncz(null));
        assertEquals("PACJENT_PRZYBYL", wizyta.getStatus());
        assertNull(wizyta.getZalecenia());
    }

    @Test
    @DisplayName("Nie można zakończyć wizyty, na którą pacjent jeszcze nie przyszedł")
    void zakonczenieZaplanowanejRzucaWyjatek() {
        // arrange - wizyta zaplanowana

        // act
        NiedozwolonaOperacjaException wyjatek = assertThrows(NiedozwolonaOperacjaException.class,
                () -> wizyta.zakoncz("Zalecenia"));

        // assert
        assertTrue(wyjatek.getMessage().contains("ZAPLANOWANA"));
        assertEquals("ZAPLANOWANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Odwołanie dzień przed wizytą zmienia status na ODWOLANA")
    void odwolanieDzienPrzedJestMozliwe() {
        // arrange
        LocalDateTime teraz = TERMIN.minusDays(1);

        // act
        wizyta.odwolaj(teraz);

        // assert
        assertEquals("ODWOLANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Odwołanie dokładnie 2 godziny przed wizytą jest jeszcze dozwolone")
    void odwolanieDokladnieDwieGodzinyPrzedJestMozliwe() {
        // arrange
        LocalDateTime teraz = TERMIN.minusHours(2);

        // act
        wizyta.odwolaj(teraz);

        // assert
        assertEquals("ODWOLANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Odwołanie minutę po granicy 2 godzin rzuca wyjątek")
    void odwolanieZaPoznoRzucaWyjatek() {
        // arrange
        LocalDateTime teraz = TERMIN.minusHours(2).plusMinutes(1);

        // act + assert
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.odwolaj(teraz));
        assertEquals("ZAPLANOWANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Nieobecność można oznaczyć dokładnie 15 minut po godzinie wizyty")
    void nieobecnoscPo15MinutachJestMozliwa() {
        // arrange
        LocalDateTime teraz = TERMIN.plusMinutes(15);

        // act
        wizyta.oznaczNieobecnosc(teraz);

        // assert
        assertEquals("NIEODBYTA", wizyta.getStatus());
        assertTrue(wizyta.czyZakonczona());
    }

    @Test
    @DisplayName("Nieobecności nie można oznaczyć 14 minut po godzinie wizyty")
    void nieobecnoscZaWczesnieRzucaWyjatek() {
        // arrange
        LocalDateTime teraz = TERMIN.plusMinutes(14);

        // act + assert
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.oznaczNieobecnosc(teraz));
        assertEquals("ZAPLANOWANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Odbytej wizyty nie można odwołać ani zmienić")
    void odbytaWizytaBlokujeOperacje() {
        // arrange
        wizyta.potwierdzPrzybycie();
        wizyta.zakoncz("Zalecenia");

        // act + assert
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.odwolaj(TERMIN.minusDays(5)));
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.potwierdzPrzybycie());
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.oznaczNieobecnosc(TERMIN.plusHours(1)));
        assertEquals("ODBYTA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Na odwołaną wizytę nie można potwierdzić przybycia")
    void odwolanaWizytaBlokujePrzybycie() {
        // arrange
        wizyta.odwolaj(TERMIN.minusDays(1));

        // act + assert
        assertThrows(NiedozwolonaOperacjaException.class, () -> wizyta.potwierdzPrzybycie());
        assertEquals("ODWOLANA", wizyta.getStatus());
    }

    @Test
    @DisplayName("Historia zapisuje kolejne statusy w odpowiedniej kolejności")
    void historiaZapisujeKolejneStany() {
        // arrange
        wizyta.potwierdzPrzybycie();
        wizyta.zakoncz("Zalecenia");

        // act
        List<String> historia = wizyta.getHistoria();

        // assert
        assertEquals(List.of("ZAPLANOWANA", "PACJENT_PRZYBYL", "ODBYTA"), historia);
    }

    @Test
    @DisplayName("Historii nie da się zmienić z zewnątrz")
    void historiaJestTylkoDoOdczytu() {
        // arrange
        List<String> historia = wizyta.getHistoria();

        // act + assert
        assertThrows(UnsupportedOperationException.class, () -> historia.add("ODBYTA"));
        assertEquals(List.of("ZAPLANOWANA"), wizyta.getHistoria());
    }
}
