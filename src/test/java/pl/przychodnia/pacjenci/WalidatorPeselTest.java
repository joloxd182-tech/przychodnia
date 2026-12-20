package pl.przychodnia.pacjenci;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WalidatorPeselTest {

    @Test
    @DisplayName("Poprawny PESEL jest akceptowany")
    void poprawnyPeselJestAkceptowany() {
        // arrange
        String pesel = "44051401359";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertTrue(wynik);
    }

    @Test
    @DisplayName("PESEL z cyfrą kontrolną 0 jest akceptowany")
    void peselZCyfraKontrolnaZeroJestAkceptowany() {
        // arrange
        String pesel = "90010112370";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertTrue(wynik);
    }

    @Test
    @DisplayName("Zła cyfra kontrolna - PESEL odrzucony")
    void zlaCyfraKontrolnaJestOdrzucana() {
        // arrange
        String pesel = "44051401358";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("Za krótki PESEL (10 cyfr) jest odrzucany")
    void zaKrotkiPeselJestOdrzucany() {
        // arrange
        String pesel = "4405140135";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("Za długi PESEL (12 cyfr) jest odrzucany")
    void zaDlugiPeselJestOdrzucany() {
        // arrange
        String pesel = "440514013590";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("PESEL z literą jest odrzucany")
    void peselZLiteraJestOdrzucany() {
        // arrange
        String pesel = "4405140135A";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("PESEL ze spacją jest odrzucany")
    void peselZeSpacjaJestOdrzucany() {
        // arrange
        String pesel = "44051 01359";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("Pusty tekst jest odrzucany")
    void pustyTekstJestOdrzucany() {
        // arrange
        String pesel = "";

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }

    @Test
    @DisplayName("null jest odrzucany zamiast rzucać wyjątek")
    void nullJestOdrzucany() {
        // arrange
        String pesel = null;

        // act
        boolean wynik = WalidatorPesel.czyPoprawny(pesel);

        // assert
        assertFalse(wynik);
    }
}
