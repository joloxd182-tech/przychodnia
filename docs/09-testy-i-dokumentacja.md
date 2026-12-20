# Testy, TDD i dokumentacja

Testy są napisane w JUnit 5 i mają układ arrange - act - assert (w kodzie oznaczony komentarzami). Uruchamiane są poleceniem:

```
mvn test
```

albo w VS Code / IntelliJ przez zieloną strzałkę obok klasy testowej. Dodatkowo GitHub Actions (`.github/workflows/testy.yml`) uruchamia wszystkie testy przy każdym pushu i pull requeście, wynik widać jako zielony albo czerwony znaczek przy commicie.

## Testy jednostkowe

| Klasa testowa | Co testuje | Liczba testów |
|---|---|---|
| `wizyty/WizytaTest` | wzorzec Stan z etapu 2 - przejścia między stanami, granice czasu (dokładnie 2 h przed wizytą, dokładnie 15 min po), operacje niedozwolone, historia | 14 |
| `pacjenci/WalidatorPeselTest` | walidacja numeru PESEL (nowa funkcjonalność, robiona metodą TDD) | 9 |

Przypadki brzegowe i błędne, które sprawdzamy:
- odwołanie wizyty dokładnie 2 godziny przed terminem (jeszcze można) i minutę później (już nie)
- oznaczenie nieobecności dokładnie 15 minut po godzinie wizyty i minutę wcześniej
- zakończenie wizyty z pustymi zaleceniami albo `null`
- operacje na wizycie odbytej i odwołanej
- PESEL za krótki, za długi, z literą, ze spacją, pusty, `null`, z cyfrą kontrolną 0

## TDD - walidator PESEL

Walidację PESEL (wymagania US1 i US7 z etapu 1) zrobiliśmy metodą TDD. W historii commitów na gałęzi `etap3/tdd-pesel` widać cykl:

1. **red** - najpierw testy i pusta klasa `WalidatorPesel`, która rzuca wyjątek. Testy nie przechodzą (czerwony znaczek w GitHub Actions).
2. **green** - najprostsza implementacja, która przechodzi wszystkie testy.
3. **refactor** - poprawienie kodu (stałe, wyrażenie regularne, wydzielona metoda liczenia cyfry kontrolnej, Javadoc). Testy dalej przechodzą.

## Test funkcjonalny - UC-03 "Umów wizytę"

`funkcjonalne/UmowWizyteTest` sprawdza scenariusze z opisu przypadku użycia UC-03 (`docs/04-przypadki-uzycia.md`) na prawdziwych klasach: `SerwisRezerwacji`, `Wizyta` i repozytorium w pamięci. Zamiast bramki SMS jest atrapa, która zapamiętuje wysłane wiadomości.

Sprawdzane scenariusze:
- scenariusz główny - pacjent umawia wizytę, termin staje się zajęty, pacjent dostaje potwierdzenie
- 6a - termin zajęty, druga osoba dostaje błąd
- 5a - pacjent nie może mieć dwóch wizyt u tego samego lekarza
- wizyta w przeszłości jest odrzucana
- po odwołaniu wizyty termin jest znowu wolny
- odwołanie nieistniejącej wizyty

Razem wszystkich testów: **29**.

## Dokumentacja kodu (Javadoc)

Publiczne klasy i metody mają komentarze Javadoc. Wygenerowana dokumentacja jest w `docs/javadoc` - żeby ją obejrzeć, otwórz `docs/javadoc/index.html` w przeglądarce (po pobraniu repozytorium).

Ponowne wygenerowanie:

```
javadoc -d docs/javadoc -sourcepath src/main/java -subpackages pl.przychodnia -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -doctitle "Przychodnia - dokumentacja kodu"
```
