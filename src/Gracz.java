import java.util.Scanner;

public class Gracz {
    private Scanner scanner;

    public Gracz(Scanner scanner) {
        this.scanner = scanner;
    }

    public void ustawStatki(Plansza plansza) {
        ustawStatek(4, plansza);
        ustawStatek(3, plansza);
        ustawStatek(2, plansza);
        ustawStatek(1, plansza);
    }

    private void ustawStatek(int rozmiar, Plansza plansza) {
        int iloscStatkow = 5 - rozmiar;

        for (int i = 1; i <= iloscStatkow; i++) {
            boolean ustawiony = false;

            while (!ustawiony) {
                System.out.println("\nUstaw swój " + rozmiar + "masztowiec (" + i + " z " + iloscStatkow + ")");

                char orientacja;
                while (true) {
                    System.out.print("Ustawiasz statek poziomo czy pionowo? (h - poziomo, v - pionowo): ");
                    orientacja = scanner.next().charAt(0);
                    if (orientacja == 'h' || orientacja == 'v') {
                        break;
                    }
                    System.out.println("Błąd: niezrozumiałe wskazania orientacji.");
                }

                System.out.print("Podaj współrzędną pionową v: ");
                int v = scanner.nextInt();
                System.out.print("Podaj współrzędną poziomą h: ");
                int h = scanner.nextInt();

                if (orientacja == 'v') {
                    if (v > 11 - rozmiar || v < 1 || h > 10 || h < 1) {
                        System.out.println("Błąd: statek wychodzi poza obszar walk.");
                        continue;
                    }
                } else {
                    if (h > 11 - rozmiar || h < 1 || v > 10 || v < 1) {
                        System.out.println("Błąd: statek wychodzi poza obszar walk.");
                        continue;
                    }
                }

                if (plansza.ustawStatek(rozmiar, v, h, orientacja == 'v')) {
                    ustawiony = true;
                    System.out.println("Statek ustawiony pomyślnie!");
                    czyscEkran();
                    plansza.rysuj();
                } else {
                    System.out.println("Błąd: wykryto kolizję ze statkami.");
                }
            }
        }
    }

    public boolean wykonajStrzal(Plansza planszaPrzeciwnika, Plansza planszaPomocnicza, Plansza planszaWlasna) {
        System.out.println("\n=== Twój strzał ===");

        int v, h;
        while (true) {
            System.out.print("Podaj współrzędną pionową celu: ");
            v = scanner.nextInt();
            System.out.print("Podaj współrzędną poziomą celu: ");
            h = scanner.nextInt();

            if (v >= 1 && v <= 10 && h >= 1 && h <= 10) {
                break;
            }
            System.out.println("Błąd: współrzędne poza obszarem walk.");
        }

        boolean trafiony = planszaPrzeciwnika.oddajStrzal(v, h);
        planszaPomocnicza.oddajStrzal(v, h);

        czyscEkran();
        System.out.println("=== Twoja plansza ===");
        planszaWlasna.rysuj();
        System.out.println("\n=== Plansza przeciwnika ===");
        planszaPomocnicza.rysuj();

        if (trafiony) {
            System.out.println("\nCel trafiony!");
        } else {
            System.out.println("\nCel chybiony!");
        }

        return trafiony;
    }

    private void czyscEkran() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}