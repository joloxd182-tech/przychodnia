# Przychodnia

System do obsługi przychodni - projekt na przedmiot Projekt.

## Skład grupy

- Adrian Mrózek (lider) - kontekst projektu, stos technologiczny, repozytorium
- Kamil Rozmus - model procesu, architektura
- Wiktor Jagosz - wymagania, przypadki użycia

## Etap 1

Dokumentacja jest w folderze `docs`:

- [Kontekst projektu](docs/01-kontekst-projektu.md)
- [Model procesu biznesowego](docs/02-model-procesu.md)
- [Wymagania](docs/03-wymagania.md)
- [Przypadki użycia](docs/04-przypadki-uzycia.md)
- [Architektura](docs/05-architektura.md)
- [Stos technologiczny](docs/06-stos-technologiczny.md)

Diagramy są w `docs/diagramy` w formacie .drawio (można je otworzyć na app.diagrams.net) i jako PNG.

## Etap 2

Wybrany wzorzec: **Stan (State)** do obsługi statusów wizyty.

- [Uzasadnienie wyboru wzorca](docs/07-wzorzec-projektowy.md)
- [Diagram klas](docs/08-diagram-klas.md)
- Kod: `src/main/java/pl/przychodnia/wizyty`
- Demo: `src/main/java/pl/przychodnia/demo/DemoWizyty.java`

Uruchomienie demo (Java 21, Maven):

```
mvn compile exec:java
```

## Etap 3

Testy jednostkowe, TDD, test funkcjonalny i dokumentacja kodu.

- [Opis testów i dokumentacji](docs/09-testy-i-dokumentacja.md)
- Testy: `src/test/java`
- Dokumentacja Javadoc: `docs/javadoc/index.html`

Uruchomienie testów:

```
mvn test
```

Zmiany wrzucamy tylko przez pull requesty, każdy PR musi zatwierdzić ktoś inny z grupy.
