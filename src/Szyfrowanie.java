import java.util.Scanner;

public class Szyfrowanie {
    public static void main(String[] args) {
        String kod = "GADERYPOLUKI";
        String napis = wczytajNapis("Podaj tekst do zaszyfrowania: ");
        String zaszyfrowany = szyfruj(napis);
        System.out.printf("Napis %s wygląda po zaszyfrowaniu ma postać %s\n", napis, zaszyfrowany);
        String odszyfrowany = szyfruj(zaszyfrowany);
        System.out.printf("Zaszyfrowany tekst %s po odszyfrowaniu ma postać %s \n", zaszyfrowany, odszyfrowany);
}


    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
        }
    private static String szyfruj(String napis) {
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