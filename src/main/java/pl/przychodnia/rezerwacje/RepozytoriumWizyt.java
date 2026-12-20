package pl.przychodnia.rezerwacje;

import pl.przychodnia.wizyty.Wizyta;

import java.util.List;
import java.util.Optional;

/**
 * Miejsce przechowywania wizyt.
 * <p>
 * Serwis rezerwacji korzysta tylko z tego interfejsu, więc nie zależy od konkretnej bazy danych.
 */
public interface RepozytoriumWizyt {

    /**
     * Zapisuje wizytę.
     *
     * @param wizyta wizyta do zapisania
     */
    void zapisz(Wizyta wizyta);

    /**
     * Szuka wizyty po numerze.
     *
     * @param id numer wizyty
     * @return znaleziona wizyta albo pusty {@link Optional}
     */
    Optional<Wizyta> znajdz(long id);

    /**
     * Zwraca wizyty lekarza.
     *
     * @param lekarz lekarz
     * @return wszystkie wizyty danego lekarza, także odwołane
     */
    List<Wizyta> wizytyLekarza(String lekarz);

    /**
     * Zwraca kolejny wolny numer wizyty.
     *
     * @return kolejny wolny numer wizyty
     */
    long nastepneId();
}
