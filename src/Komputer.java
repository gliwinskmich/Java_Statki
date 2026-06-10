import java.util.Random;

public class Komputer {
    private Random random;

    public Komputer() {
        random = new Random();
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
                boolean pionowo = random.nextBoolean();
                int v, h;

                if (pionowo) {
                    v = random.nextInt(11 - rozmiar) + 1;
                    h = random.nextInt(10) + 1;
                } else {
                    v = random.nextInt(10) + 1;
                    h = random.nextInt(11 - rozmiar) + 1;
                }

                if (plansza.ustawStatek(rozmiar, v, h, pionowo)) {
                    ustawiony = true;
                }
            }
        }
    }

    public boolean wykonajStrzal(Plansza planszaGracza, Plansza planszaPomocnicza, Plansza planszaWlasna) {
        System.out.println("\n=== Strzał komputera ===");
        czekaj(3000);

        int v, h;
        do {
            v = random.nextInt(10) + 1;
            h = random.nextInt(10) + 1;
        } while (planszaGracza.getPole(v, h) == '+' || planszaGracza.getPole(v, h) == 'X');

        boolean trafiony = planszaGracza.oddajStrzal(v, h);

        czyscEkran();
        System.out.println("=== Twoja plansza ===");
        planszaGracza.rysuj();
        System.out.println("\n=== Plansza przeciwnika ===");
        planszaPomocnicza.rysuj();

        if (trafiony) {
            System.out.println("\nKomputer trafił w pole (" + v + ", " + h + ")!");

            // Prosta logika szukania kolejnych trafień wokół
            if (random.nextInt(4) == 0) {
                // Próba trafienia w sąsiednie pola
                int[][] kierunki = {{-1,0}, {1,0}, {0,-1}, {0,1}};
                for (int[] kierunek : kierunki) {
                    int nowyV = v + kierunek[0];
                    int nowyH = h + kierunek[1];
                    if (nowyV >= 1 && nowyV <= 10 && nowyH >= 1 && nowyH <= 10) {
                        if (planszaGracza.getPole(nowyV, nowyH) == 'O') {
                            // Logika do rozwinięcia
                            break;
                        }
                    }
                }
            }
        } else {
            System.out.println("\nKomputer chybił w pole (" + v + ", " + h + ")!");
        }

        return trafiony;
    }

    private void czekaj(int milisekundy) {
        try {
            Thread.sleep(milisekundy);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void czyscEkran() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}