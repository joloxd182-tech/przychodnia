package pl.przychodnia.rezerwacje;

import pl.przychodnia.wizyty.Wizyta;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Proste repozytorium trzymające wizyty w pamięci.
 * Używane w demo i testach zamiast prawdziwej bazy danych.
 */
public class RepozytoriumWizytWPamieci implements RepozytoriumWizyt {

    private final Map<Long, Wizyta> wizyty = new LinkedHashMap<>();
    private long licznik = 0;

    /** Tworzy puste repozytorium. */
    public RepozytoriumWizytWPamieci() {
    }

    @Override
    public void zapisz(Wizyta wizyta) {
        wizyty.put(wizyta.getId(), wizyta);
    }

    @Override
    public Optional<Wizyta> znajdz(long id) {
        return Optional.ofNullable(wizyty.get(id));
    }

    @Override
    public List<Wizyta> wizytyLekarza(String lekarz) {
        List<Wizyta> wynik = new ArrayList<>();
        for (Wizyta w : wizyty.values()) {
            if (w.getLekarz().equals(lekarz)) {
                wynik.add(w);
            }
        }
        return wynik;
    }

    @Override
    public long nastepneId() {
        return ++licznik;
    }
}
