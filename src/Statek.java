public class Statek {
    private int rozmiar;
    private int pozycjaV;
    private int pozycjaH;
    private boolean pionowo;
    private boolean czyZatopiony;
    private int trafienia;

    public Statek(int rozmiar, int v, int h, boolean pionowo) {
        this.rozmiar = rozmiar;
        this.pozycjaV = v;
        this.pozycjaH = h;
        this.pionowo = pionowo;
        this.czyZatopiony = false;
        this.trafienia = 0;
    }

    public boolean trafiony() {
        trafienia++;
        if (trafienia == rozmiar) {
            czyZatopiony = true;
        }
        return czyZatopiony;
    }

    public boolean isCzyZatopiony() {
        return czyZatopiony;
    }

    public int getRozmiar() {
        return rozmiar;
    }

    public int getPozycjaV() {
        return pozycjaV;
    }

    public int getPozycjaH() {
        return pozycjaH;
    }

    public boolean isPionowo() {
        return pionowo;
    }
}