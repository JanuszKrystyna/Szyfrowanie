import java.util.Scanner;

/**
 * Program szyfrujący metogą GADERYPOLUKI
 */
public class Szyfrowanie {
    /**
     * Główna funkcja uruchomieniowa
     * @param args - nie używania
     */
    public static void main(String[] args) {
        String kod = "GADERYPOLUKI";
        String napis = wczytajNapis("Podaj tekst do zaszyfrowania: ");
        String zaszyfrowany = szyfruj(napis);
        System.out.printf("Napis %s wygląda po zaszyfrowaniu ma postać %s\n", napis, zaszyfrowany);
        String odszyfrowany = szyfruj(zaszyfrowany);
        System.out.printf("Zaszyfrowany tekst %s po odszyfrowaniu ma postać %s \n", zaszyfrowany, odszyfrowany);
}

    /**
     * Metoda wczytująca
     * @param s instrukcja dla użytkownika
     * @return wprowadzony przez użytkownika tekst
     */
    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
        }

    /**
     * Metoda do szyfrowania metodą GADERYPOLUKI
     * @param napis szyfrowany napis
     * @return zaszyfrowany napis
     */
    private static String szyfruj(String napis) {
        //kod szyfrujący
        final String KOD = "GADERYPOLUKI";
        napis = napis.toUpperCase(); //PROGRAM
        String zaszyfrowany = "";
        for (int i = 0; i < napis.length(); i++) {
            char  litera = napis.charAt(i);
            int pozycja = KOD.indexOf(litera);
            if(pozycja < 0) zaszyfrowany += litera;
            else {
                //GADERYPOLUKI
                //012345678901
                if (pozycja % 2 == 0) pozycja++;
                else pozycja--;
                zaszyfrowany += KOD.charAt(pozycja);
            }
        }
        return zaszyfrowany;
    }
}