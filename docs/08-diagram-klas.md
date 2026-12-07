# Diagram klas - wzorzec Stan

Pliki:
- `diagramy/diagram-klas-stan.drawio` - plik źródłowy
- `diagramy/diagram-klas-stan.png` - obraz

![Diagram klas](diagramy/diagram-klas-stan.png)

## Opis

- `Wizyta` przechowuje dane wizyty i aktualny stan (`stan: StanWizyty`). Metody takie jak `odwolaj()` czy `zakoncz()` przekazują wywołanie do obiektu stanu.
- `StanWizyty` to interfejs z operacjami, które można wykonać na wizycie.
- `StanBazowy` implementuje ten interfejs. Domyślnie każda operacja rzuca `NiedozwolonaOperacjaException`, więc stany nie muszą powtarzać tego samego kodu.
- `Zaplanowana`, `PacjentPrzybyl`, `Odbyta`, `Odwolana` i `Nieodbyta` dziedziczą po `StanBazowy` i nadpisują tylko dozwolone operacje. Zmieniają stan wizyty przez `zmienStan()`.
- `Odbyta`, `Odwolana` i `Nieodbyta` są stanami końcowymi (`czyKoncowy()` zwraca `true`).
- `DemoWizyty` tylko korzysta z klasy `Wizyta` i pokazuje działanie na konsoli.
