package pl.przychodnia.pacjenci;

public final class WalidatorPesel {

    private WalidatorPesel() {
    }

    public static boolean czyPoprawny(String pesel) {
        if (pesel == null) {
            return false;
        }
        if (pesel.length() != 11) {
            return false;
        }
        for (int i = 0; i < pesel.length(); i++) {
            char c = pesel.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        int[] wagi = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            suma = suma + (pesel.charAt(i) - '0') * wagi[i];
        }
        int kontrolna = (10 - suma % 10) % 10;
        if (kontrolna == pesel.charAt(10) - '0') {
            return true;
        } else {
            return false;
        }
    }
}
