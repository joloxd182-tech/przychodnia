# Wzorzec projektowy - Stan (State)

Źródło: https://refactoring.guru/pl/design-patterns/state

## Jaki problem mamy

Wizyta w naszym systemie przechodzi przez kilka statusów:

- zaplanowana - pacjent się zapisał
- pacjent przybył - rejestratorka potwierdziła, że pacjent jest w przychodni
- odbyta - lekarz zakończył wizytę
- odwołana - pacjent albo rejestratorka odwołali wizytę
- nieodbyta - pacjent nie przyszedł

Od statusu zależy, co można z wizytą zrobić. Na przykład:

- odwołać można tylko zaplanowaną wizytę i najpóźniej 2 godziny przed terminem
- nieobecność można zaznaczyć dopiero 15 minut po godzinie wizyty
- zakończyć wizytę można tylko wtedy, gdy pacjent przyszedł, i trzeba wpisać zalecenia
- odbytej, odwołanej ani nieodbytej wizyty nie można już zmieniać

Gdybyśmy to zrobili w zwykły sposób, każda metoda w klasie `Wizyta` miałaby duży `if` albo `switch` po statusie. Przy każdym nowym statusie (np. "przerwana", o której pisaliśmy w etapie 1) trzeba by było poprawiać wszystkie te metody i łatwo coś pominąć.

## Jak rozwiązuje to wzorzec Stan

Każdy status to osobna klasa, która sama wie, co jest w nim dozwolone i do jakiego statusu można przejść. Klasa `Wizyta` nie sprawdza statusu, tylko przekazuje wywołanie do aktualnego stanu.

- `Wizyta` - kontekst, trzyma aktualny stan
- `StanWizyty` - interfejs ze wszystkimi operacjami
- `StanBazowy` - klasa abstrakcyjna, domyślnie każda operacja rzuca wyjątek `NiedozwolonaOperacjaException`
- `Zaplanowana`, `PacjentPrzybyl`, `Odbyta`, `Odwolana`, `Nieodbyta` - konkretne stany, każdy nadpisuje tylko te operacje, które w nim są dozwolone

Przejścia między stanami:

```
Zaplanowana --potwierdzPrzybycie()--> PacjentPrzybyl --zakoncz()--> Odbyta
Zaplanowana --odwolaj()-------------> Odwolana
Zaplanowana --oznaczNieobecnosc()---> Nieodbyta
```

## W którym miejscu systemu

Moduł "Grafik i wizyty" z naszej architektury (etap 1). Status wizyty zmieniają różne osoby: pacjent przy odwoływaniu, rejestratorka przy potwierdzaniu przyjścia lub nieobecności, lekarz przy kończeniu wizyty. Wszystkie te zasady są teraz w jednym miejscu, w klasach stanów.

## Dlaczego ten wzorzec, a nie inny

- Pasuje do naszego problemu, bo mamy obiekt, który zachowuje się inaczej zależnie od statusu, a statusów jest kilka i będzie ich więcej.
- Dodanie nowego statusu to nowa klasa, bez ruszania pozostałych (zasada otwarte-zamknięte).
- Każda klasa stanu jest mała i łatwo ją przetestować osobno, co przyda się w etapie 3 (TDD).
- Rozważaliśmy też Obserwatora (do powiadomień SMS po zmianie wizyty) i Strategię (do wyboru kanału powiadomień). Obserwator przyda się później, ale najwięcej reguł biznesowych i najwięcej ifów było właśnie przy statusach wizyty, więc wybraliśmy Stan.

## Implementacja

Kod jest w `src/main/java/pl/przychodnia/wizyty`. Logika nie korzysta z konsoli, plików ani bazy danych. Aktualny czas jest przekazywany jako parametr (`teraz`), a nie pobierany w środku, dzięki czemu w testach można podać dowolną datę.

Demo jest w klasie `pl.przychodnia.demo.DemoWizyty` i tylko ono wypisuje coś na ekran. Pokazuje normalną wizytę, odwołanie, odwołanie za późno, nieobecność pacjenta i próby niedozwolonych operacji.

Uruchomienie:
```
mvn compile exec:java
```
albo w IntelliJ: prawy przycisk na `DemoWizyty` → Run.

Diagram klas: [08-diagram-klas.md](08-diagram-klas.md)
