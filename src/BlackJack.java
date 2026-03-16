
import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {

        // --- DOBRODOŠLICA ---
        System.out.println("==========================================");
        System.out.println("       DOBRODOŠLI NA BLACKJACK STOL       ");
        System.out.println("==========================================");

        // --- INICIJALIZACIJA DEKOVA ---
        Dek igranjeDeka = new Dek();
        igranjeDeka.napraviFullDek();
        igranjeDeka.mijesanje();

        Dek igracDek = new Dek();
        Dek dilerDek = new Dek();

        double igracNovac = 100.00;
        Scanner userInput = new Scanner(System.in);

        // --- GLAVNA PETLJA IGRE ---
        while (igracNovac > 0) {

            // 1. Postavljanje uloga
            System.out.println("\n[💰] STANJE RAČUNA: €" + igracNovac);
            System.out.print("[💵] Koliko želiš uložiti? > ");
            double igracevBet = userInput.nextDouble();

            if (igracevBet > igracNovac) {
                System.out.println("\n[!] GREŠKA: Nemaš dovoljno novca za taj ulog!");
                continue;
            }

            boolean zavrsiRundu = false;

            // 2. Dijeljenje karata
            System.out.println("\n* Diler dijeli karte... *");
            igracDek.draw(igranjeDeka);
            igracDek.draw(igranjeDeka);
            dilerDek.draw(igranjeDeka);
            dilerDek.draw(igranjeDeka);

            // 3. UNUTARNJA PETLJA - IGRACEV RED
            while (true) {
                // --- PROLJEPŠAN PRIKAZ RUKE ---
                System.out.println("\n==========================================");
                System.out.println("             TRENUTNO STANJE              ");
                System.out.println("==========================================");
                System.out.println(" [TVOJA RUKA]: " + igracDek.toString());
                System.out.println(" [UKUPNA VRIJEDNOST]: " + igracDek.vrijednostKarata());
                System.out.println("------------------------------------------");
                System.out.println(" [DILEROVA KARTA]: [" + dilerDek.getKarte(0).toString() + "] i [SKRIVENA]");
                System.out.println("==========================================");

                System.out.print("\nŠto želiš? (1) HIT | (2) STAND > ");
                int odgovor = userInput.nextInt();

                // --- HIT ---
                if (odgovor == 1) {
                    igracDek.draw(igranjeDeka);
                    System.out.println("\n-> Izvukao/la si: " + igracDek.getKarte(igracDek.velicinaDeka() - 1).toString());

                    if (igracDek.vrijednostKarata() > 21) {
                        System.out.println("\n[!!!] BUST! Prešao/la si 21. Vrijednost: " + igracDek.vrijednostKarata());
                        igracNovac -= igracevBet;
                        zavrsiRundu = true;
                        break;
                    }
                }

                // --- STAND ---
                if (odgovor == 2) {
                    break;
                }
            }

            // --- DILEROV RED ---
            if (!zavrsiRundu) {
                System.out.println("\n--- DILEROV RED ---");
                System.out.println("Diler otkriva karte: " + dilerDek.toString());

                // Provjera je li diler već jači
                if ((dilerDek.vrijednostKarata() > igracDek.vrijednostKarata())) {
                    System.out.println("Diler ima jaču ruku.");
                    // Ne breakamo ovdje jer diler mora završiti izvlačenje po pravilima (do 17)
                }

                // Diler izvlači do 17
                while ((dilerDek.vrijednostKarata() < 17)) {
                    dilerDek.draw(igranjeDeka);
                    System.out.println("Diler izvlači: " + dilerDek.getKarte(dilerDek.velicinaDeka() - 1).toString());
                }

                System.out.println("Ukupna vrijednost dilera: " + dilerDek.vrijednostKarata());

                // --- ODREĐIVANJE POBJEDNIKA ---
                System.out.println("\n------------------------------------------");
                if (dilerDek.vrijednostKarata() > 21) {
                    System.out.println("[🏆] DILER JE BUSTAO! Pobijedio/la si ruku.");
                    igracNovac += igracevBet;
                } else if (igracDek.vrijednostKarata() == dilerDek.vrijednostKarata()) {
                    System.out.println("[🌓] NERJEŠENO (Push). Ulog ti je vraćen.");
                } else if (igracDek.vrijednostKarata() > dilerDek.vrijednostKarata()) {
                    System.out.println("[🏆] POBIJEDIO/LA SI! Tvoja ruka je jača.");
                    igracNovac += igracevBet;
                } else {
                    System.out.println("[💀] IZGUBIO/LA SI. Diler je jači.");
                    igracNovac -= igracevBet;
                }
                System.out.println("------------------------------------------");
                zavrsiRundu = true;
            }

            // Čišćenje stolova za novu rundu
            igracDek.prazniDek(igranjeDeka);
            dilerDek.prazniDek(igranjeDeka);

            if (igracNovac <= 0) {
                System.out.println("\n******************************************");
                System.out.println("* GAME OVER - OSTALI STE BEZ NOVACA!     *");
                System.out.println("******************************************");
                break;
            }
        }
    }
}