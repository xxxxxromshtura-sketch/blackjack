public class Karte {

    private Spil spil;
    private Vrijednost vrijednost;

    public Karte(Spil spil, Vrijednost vrijednost) {
        this.spil=spil;
        this.vrijednost=vrijednost;
    }

    public String toString() {
        return this.spil.toString() + " " + this.vrijednost.toString();
    }

    public Vrijednost getVrijednost() {
        return vrijednost;
    }
    public Spil getSpil() {
        return spil;
    }
    public void setSpil(Spil spil) {
        this.spil = spil;
    }
    public void setVrijednost(Vrijednost vrijednost) {
        this.vrijednost = vrijednost;
    }
}
