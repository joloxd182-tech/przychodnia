package pl.przychodnia.demo;

import pl.przychodnia.wizyty.NiedozwolonaOperacjaException;
import pl.przychodnia.wizyty.Wizyta;

import java.time.LocalDateTime;

/**
 * Krótkie demo działania wzorca Stan na wizytach.
 * Jako jedyna klasa wypisuje coś na konsolę.
 */
public class DemoWizyty {

    private DemoWizyty() {
    }

    /**
     * Uruchamia kilka scenariuszy wizyt i wypisuje wyniki.
     *
     * @param args nieużywane
     */
    public static void main(String[] args) {
        LocalDateTime termin = LocalDateTime.of(2026, 12, 15, 10, 0);

        System.out.println("=== Scenariusz 1: normalna wizyta ===");
        Wizyta w1 = new Wizyta(1, "Jan Kowalski", "dr Nowak", termin);
        pokaz(w1);
        w1.potwierdzPrzybycie();
        pokaz(w1);
        w1.zakoncz("Odpoczynek, dużo płynów, kontrola za 7 dni");
        pokaz(w1);
        System.out.println("Zalecenia: " + w1.getZalecenia());
        System.out.println("Historia: " + w1.getHistoria());

        System.out.println();
        System.out.println("=== Scenariusz 2: odwołanie z wyprzedzeniem ===");
        Wizyta w2 = new Wizyta(2, "Anna Wiśniewska", "dr Nowak", termin);
        w2.odwolaj(termin.minusDays(1));
        pokaz(w2);

        System.out.println();
        System.out.println("=== Scenariusz 3: odwołanie za późno ===");
        Wizyta w3 = new Wizyta(3, "Piotr Zieliński", "dr Lis", termin);
        sprobuj(() -> w3.odwolaj(termin.minusMinutes(30)));
        pokaz(w3);

        System.out.println();
        System.out.println("=== Scenariusz 4: pacjent nie przyszedł ===");
        Wizyta w4 = new Wizyta(4, "Ewa Mazur", "dr Lis", termin);
        sprobuj(() -> w4.oznaczNieobecnosc(termin.plusMinutes(5)));
        w4.oznaczNieobecnosc(termin.plusMinutes(20));
        pokaz(w4);

        System.out.println();
        System.out.println("=== Scenariusz 5: niedozwolone operacje ===");
        sprobuj(() -> w1.odwolaj(termin.minusDays(2)));
        sprobuj(() -> w2.potwierdzPrzybycie());
        sprobuj(() -> new Wizyta(5, "Tomasz Kaczmarek", "dr Nowak", termin).zakoncz("brak"));
    }

    private static void pokaz(Wizyta w) {
        System.out.println("Wizyta #" + w.getId() + " (" + w.getPacjent() + ", " + w.getLekarz()
                + ") -> " + w.getStatus());
    }

    private static void sprobuj(Runnable akcja) {
        try {
            akcja.run();
        } catch (NiedozwolonaOperacjaException e) {
            System.out.println("Błąd: " + e.getMessage());
        }
    }
}
