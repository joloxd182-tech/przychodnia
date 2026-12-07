package pl.przychodnia.wizyty;

public class NiedozwolonaOperacjaException extends RuntimeException {

    public NiedozwolonaOperacjaException(String komunikat) {
        super(komunikat);
    }
}
