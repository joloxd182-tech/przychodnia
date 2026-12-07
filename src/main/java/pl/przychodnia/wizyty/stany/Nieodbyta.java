package pl.przychodnia.wizyty.stany;

public class Nieodbyta extends StanBazowy {

    @Override
    public String nazwa() {
        return "NIEODBYTA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
