public class Deskovka {
    private String nazev;
    private boolean koupena;
    private int hodnoceni;

    public Deskovka(String nazev, boolean koupena, int hodnoceni) {
        this.nazev = nazev;
        this.koupena = koupena;
        this.hodnoceni = hodnoceni;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public boolean isKoupena() {
        return koupena;
    }

    public void setKoupena(boolean koupena) {
        this.koupena = koupena;
    }

    public int getHodnoceni() {
        return hodnoceni;
    }

    public void setHodnoceni(int hodnoceni) {
        this.hodnoceni = hodnoceni;
    }
}
