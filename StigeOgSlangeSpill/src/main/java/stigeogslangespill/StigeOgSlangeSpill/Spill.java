package stigeogslangespill.StigeOgSlangeSpill;

import java.util.List;

public class Spill {
	
    private List<Spiller> spillere;
    private KastTerning terning = new KastTerning();
    private int naaverendeSpiller = 0;
    private boolean ferdig = false;
    private Brett brett;

    public Spill(List<Spiller> spillere, Brett brett) {
        this.spillere = spillere;
        this.brett = brett;
    }

    /**
     * Spiller en runde for den nåværende spilleren
     */
    public void spillRunde() {
        if (ferdig) return;

        Spiller spiller = spillere.get(naaverendeSpiller);
        int kast = terning.kast();

        System.out.println(
            spiller.getNavn() + " (" +
            spiller.getBrikke().getFarge() +
            ") kastet " + kast + " og er nå på rute " + spiller.getPosisjon()
        );

        if (kast == 6) {
            spiller.inkrementerSeksere();
            if (spiller.getTellerAvSeksere() == 3) {
                System.out.println("Tre seksere! Tilbake til start.");
                spiller.getBrikke().nullStill();
                spiller.nullStillSeksere();
                nesteSpiller();
                return;
            }
        } else {
            spiller.nullStillSeksere();
        }

        int gammelPosisjon = spiller.getPosisjon();
        spiller.flytt(kast);

        int etterKast = spiller.getPosisjon();
        int nyPosisjon = brett.hentNyPosisjon(etterKast);

        if(nyPosisjon != etterKast){
            System.out.println("Slange eller stige! Flytter fra rute " + etterKast + " til rute " + nyPosisjon);
            spiller.getBrikke().setPosisjon(nyPosisjon);
        }
        if(brett.erSisteRute(nyPosisjon)){
            System.out.println(spiller.getNavn() + " er nå på rute " + nyPosisjon + " og har vunnet spillet!");
            ferdig = true;
            return;
        }

        if (kast != 6) {
            nesteSpiller();
        }
    }

    /**
     * Går til neste spiller
     */
    private void nesteSpiller() {
        naaverendeSpiller = (naaverendeSpiller + 1) % spillere.size();
    }

    /**
     * Sjekker om spillet er ferdig
     * @return ferdig (true hvis spillet er ferdig, false ellers)
     */
    public boolean erFerdig() {
        return ferdig;
    }

}
