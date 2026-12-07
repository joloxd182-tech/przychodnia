package pl.przychodnia.wizyty.stany;

public class Odwolana extends StanBazowy {

    @Override
    public String nazwa() {
        return "ODWOLANA";
    }

    @Override
    public boolean czyKoncowy() {
        return true;
    }
}
