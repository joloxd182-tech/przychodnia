package pl.przychodnia.wizyty.stany;

public class Odbyta extends StanBazowy {

    @Override
    public String nazwa() {
        return "ODBYTA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
