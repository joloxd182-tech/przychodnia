package pl.przychodnia.wizyty;

import pl.przychodnia.wizyty.stany.Zaplanowana;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Wizyta {

    private final long id;
    private final String pacjent;
    private final String lekarz;
    private final LocalDateTime termin;
    private StanWizyty stan;
    private String zalecenia;
    private final List<String> historia = new ArrayList<>();

    public Wizyta(long id, String pacjent, String lekarz, LocalDateTime termin) {
        this.id = id;
        this.pacjent = pacjent;
        this.lekarz = lekarz;
        this.termin = termin;
        zmienStan(new Zaplanowana());
    }

    public void potwierdzPrzybycie() {
        stan.potwierdzPrzybycie(this);
    }

    public void zakoncz(String zalecenia) {
        stan.zakoncz(this, zalecenia);
    }

    public void odwolaj(LocalDateTime teraz) {
        stan.odwolaj(this, teraz);
    }

    public void oznaczNieobecnosc(LocalDateTime teraz) {
        stan.oznaczNieobecnosc(this, teraz);
    }

    public void zmienStan(StanWizyty nowyStan) {
        this.stan = nowyStan;
        historia.add(nowyStan.nazwa());
    }

    public void ustawZalecenia(String zalecenia) {
        this.zalecenia = zalecenia;
    }

    public String getStatus() {
        return stan.nazwa();
    }

    public boolean czyZakonczona() {
        return stan.czyKoncowy();
    }

    public long getId() {
        return id;
    }

    public String getPacjent() {
        return pacjent;
    }

    public String getLekarz() {
        return lekarz;
    }

    public LocalDateTime getTermin() {
        return termin;
    }

    public String getZalecenia() {
        return zalecenia;
    }

    public List<String> getHistoria() {
        return List.copyOf(historia);
    }
}
