import java.util.Scanner;

public class GraStatki {
    private static Plansza planszaGracza;
    private static Plansza planszaKomputera;
    private static Plansza planszaPomocnicza;
    private static Komputer komputer;
    private static Gracz gracz;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        // Inicjalizacja plansz
        planszaGracza = new Plansza();
        planszaKomputera = new Plansza();
        planszaPomocnicza = new Plansza();

        komputer = new Komputer();
        gracz = new Gracz(scanner);

        // Ustawianie statków
        System.out.println("=== Ustawianie statków komputera ===");
        komputer.ustawStatki(planszaKomputera);

        System.out.println("\n=== Ustawianie statków gracza ===");
        gracz.ustawStatki(planszaGracza);

        // Rozpoczęcie gry
        System.out.println("\n=== Rozpoczynamy grę! ===");
        planszaPomocnicza.rysuj();

        // Główna pętla gry
        for (int i = 0; i < 100; i++) {
            if (gracz.wykonajStrzal(planszaKomputera, planszaPomocnicza, planszaGracza)) {
                if (sprawdzKoniecGry(planszaKomputera)) {
                    System.out.println("Zwycięstwo! Gracz wygrał!");
                    break;
                }
            }

            if (komputer.wykonajStrzal(planszaGracza, planszaPomocnicza, planszaKomputera)) {
                if (sprawdzKoniecGry(planszaGracza)) {
                    System.out.println("Koniec gry! Komputer wygrał!");
                    break;
                }
            }
        }

        scanner.close();
    }

    private static boolean sprawdzKoniecGry(Plansza plansza) {
        return plansza.policzTrafienia() == 20;
    }
}