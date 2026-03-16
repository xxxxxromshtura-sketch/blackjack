import java.util.ArrayList;
import java.util.Random;

public class Dek {

    private ArrayList<Karte> karte;

    public Dek() {
    this.karte = new ArrayList<>();
    }

    public void napraviFullDek(){
        // Generira kartice
        for(Spil karteSpil : Spil.values()){
            for(Vrijednost vrijednost : Vrijednost.values()){
                //Dodaje nove karte
                this.karte.add(new Karte(karteSpil, vrijednost));
            }

        }

    }
        public void mijesanje(){
        ArrayList<Karte> tempDek = new ArrayList<Karte>();

        Random random = new Random();
        int randomCardIndex = 0;
        int originalVeličina = this.karte.size();
        for(int i = 0; i < originalVeličina; i++){
            randomCardIndex = random.nextInt((this.karte.size()-1 - 0) + 1) + 0;
            tempDek.add(this.karte.get(randomCardIndex));
            this.karte.remove(randomCardIndex);
        }

        this.karte = tempDek;

    }

    public String toString(){
        String s = "";
        for(Karte jednaKarta : this.karte){
            s += "\n" + jednaKarta.toString();
        }
        return s;
    }

    public void izbrisiKartu(int i){
        this.karte.remove(i);
    }

    public Karte getKarte(int i){
        return this.karte.get(i);
    }
    public void addKarte(Karte addKarte){
        this.karte.add(addKarte);
    }

    public void draw(Dek dolaziOd) {
        this.karte.add(dolaziOd.getKarte(0));
        dolaziOd.izbrisiKartu(0);
    }

    public int velicinaDeka(){
        return this.karte.size();
    }

    public void prazniDek(Dek moveTo){
        int thisDekSize = this.karte.size();
        for (int i = 0; i < thisDekSize; i++) {
            moveTo.addKarte(this.getKarte(i));
        }
        for (int i= 0; i < thisDekSize; i++){
            this.izbrisiKartu(0);
        }
    }

    public int vrijednostKarata(){
        int ukupnaVrijednost = 0;
        int asevi = 0;

        for(Karte jednaKarta : this.karte){
            switch(jednaKarta.getVrijednost()){
                case DVA: ukupnaVrijednost +=2; break;
                case TRI: ukupnaVrijednost +=3; break;
                case ČETIRI: ukupnaVrijednost +=4; break;
                case PET: ukupnaVrijednost +=5; break;
                case ŠEST: ukupnaVrijednost +=6; break;
                case SEDAM: ukupnaVrijednost +=7; break;
                case OSAM: ukupnaVrijednost +=8; break;
                case DEVET: ukupnaVrijednost +=9; break;
                case DESET:  ukupnaVrijednost +=10; break;
                case DEČKO: ukupnaVrijednost +=10; break;
                case DAMA: ukupnaVrijednost +=10; break;
                case KRALJ: ukupnaVrijednost +=10; break;
                case AS: ukupnaVrijednost +=1; break;
            }
        }

        for (int i = 0; i < asevi; i++) {

            if(ukupnaVrijednost > 10){
                ukupnaVrijednost += 1;
            }
            else{
                    ukupnaVrijednost += 11;
            }
        }

        return ukupnaVrijednost;
    }
}
