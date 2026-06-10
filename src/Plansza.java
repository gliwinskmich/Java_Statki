public class Plansza {
    private char[][] plansza;
    private static final int ROZMIAR = 11;

    public Plansza() {
        plansza = new char[ROZMIAR][ROZMIAR];
        inicjalizujPlansze();
    }

    private void inicjalizujPlansze() {
        // Nagłówki
        plansza[0][0] = ' ';
        for (int i = 1; i < ROZMIAR; i++) {
            plansza[0][i] = (char) ('0' + (i % 10));
            plansza[i][0] = (char) ('0' + (i % 10));
        }

        // Wypełnienie planszy
        for (int i = 1; i < ROZMIAR; i++) {
            for (int j = 1; j < ROZMIAR; j++) {
                plansza[i][j] = '-';
            }
        }
    }

    public void rysuj() {
        for (int i = 0; i < ROZMIAR; i++) {
            for (int j = 0; j < ROZMIAR; j++) {
                System.out.print(plansza[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean ustawStatek(int n, int v, int h, boolean pionowo) {
        if (pionowo) {
            if (sprawdzPustePolaPionowo(n, v, h)) {
                for (int i = 0; i < n; i++) {
                    plansza[v + i][h] = 'O';
                }
                return true;
            }
        } else {
            if (sprawdzPustePolaPoziomo(n, v, h)) {
                for (int i = 0; i < n; i++) {
                    plansza[v][h + i] = 'O';
                }
                return true;
            }
        }
        return false;
    }

    private boolean sprawdzPustePolaPionowo(int n, int v, int h) {
        int licznik = 0;
        for (int i = 0; i < n + 2; i++) {
            for (int j = 0; j < 3; j++) {
                if (v - 1 + i >= 1 && v - 1 + i < ROZMIAR &&
                        h - 1 + j >= 1 && h - 1 + j < ROZMIAR) {
                    if (plansza[v - 1 + i][h - 1 + j] != 'O') {
                        licznik++;
                    }
                }
            }
        }
        int oczekiwanyLicznik = (n == 1) ? 9 : (n == 2) ? 12 : (n == 3) ? 15 : 18;
        return licznik == oczekiwanyLicznik;
    }

    private boolean sprawdzPustePolaPoziomo(int n, int v, int h) {
        int licznik = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < n + 2; j++) {
                if (v - 1 + i >= 1 && v - 1 + i < ROZMIAR &&
                        h - 1 + j >= 1 && h - 1 + j < ROZMIAR) {
                    if (plansza[v - 1 + i][h - 1 + j] != 'O') {
                        licznik++;
                    }
                }
            }
        }
        int oczekiwanyLicznik = (n == 1) ? 9 : (n == 2) ? 12 : (n == 3) ? 15 : 18;
        return licznik == oczekiwanyLicznik;
    }

    public boolean oddajStrzal(int v, int h) {
        if (plansza[v][h] == 'O') {
            plansza[v][h] = 'X';
            return true;
        } else if (plansza[v][h] == '-') {
            plansza[v][h] = '+';
            return false;
        }
        return false;
    }

    public int policzTrafienia() {
        int licznik = 0;
        for (int i = 1; i < ROZMIAR; i++) {
            for (int j = 1; j < ROZMIAR; j++) {
                if (plansza[i][j] == 'X') {
                    licznik++;
                }
            }
        }
        return licznik;
    }

    public char getPole(int v, int h) {
        return plansza[v][h];
    }
}