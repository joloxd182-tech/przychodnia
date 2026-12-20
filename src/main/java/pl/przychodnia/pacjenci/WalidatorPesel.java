package pl.przychodnia.pacjenci;

import java.util.regex.Pattern;

/**
 * Sprawdzanie poprawności numeru PESEL (wymagania US1 i US7).
 * <p>
 * PESEL jest poprawny, gdy ma dokładnie 11 cyfr, a ostatnia cyfra
 * zgadza się z cyfrą kontrolną liczoną z wag 1, 3, 7, 9.
 */
public final class WalidatorPesel {

    private static final Pattern JEDENASCIE_CYFR = Pattern.compile("[0-9]{11}");
    private static final int[] WAGI = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};

    private WalidatorPesel() {
    }

    /**
     * Sprawdza, czy podany tekst jest poprawnym numerem PESEL.
     *
     * @param pesel numer do sprawdzenia, może być {@code null}
     * @return {@code true}, jeśli numer jest poprawny
     */
    public static boolean czyPoprawny(String pesel) {
        if (pesel == null || !JEDENASCIE_CYFR.matcher(pesel).matches()) {
            return false;
        }
        return obliczCyfreKontrolna(pesel) == cyfra(pesel, 10);
    }

    private static int obliczCyfreKontrolna(String pesel) {
        int suma = 0;
        for (int i = 0; i < WAGI.length; i++) {
            suma += cyfra(pesel, i) * WAGI[i];
        }
        return (10 - suma % 10) % 10;
    }

    private static int cyfra(String pesel, int pozycja) {
        return pesel.charAt(pozycja) - '0';
    }
}
