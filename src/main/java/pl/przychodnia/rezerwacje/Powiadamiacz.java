package pl.przychodnia.rezerwacje;

/**
 * Wysyłanie powiadomień do pacjenta (SMS albo e-mail).
 * <p>
 * W systemie będzie tu bramka SMS, w testach - atrapa zapamiętująca wiadomości.
 */
public interface Powiadamiacz {

    /**
     * Wysyła wiadomość do pacjenta.
     *
     * @param pacjent odbiorca
     * @param tresc   treść wiadomości
     */
    void wyslij(String pacjent, String tresc);
}
