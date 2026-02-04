package stigeogslangespill.StigeOgSlangeSpill;

public class Spiller {

	   private String navn;
	    private Brikke brikke;
	    int tellerAvSeksere = 0;

	    public Spiller(String navn, BrikkeFarger farge) {
	        this.navn = navn;
	        this.brikke = new Brikke(farge);
	    }
	    
	    public Brikke getBrikke() {
	        return brikke;
	    }

	    public String getNavn() {
	        return navn;
	    }

	    public int getPosisjon() {
	        return brikke.getPosisjon();
	    }

	    /**
	     * Flytter spilleren et gitt antall steg
	     * @param steg antall steg å flytte
	     */
	    public void flytt(int steg){
	       brikke.flytt(steg);
	}

	/**
	 * Øker teller for antall seksere kastet for å kunne flytte spiller til rute 1 ved 3 seksere på rad
	 */
	public void inkrementerSeksere(){
	    tellerAvSeksere++;
	}

	/**
	 * Nullstiller teller for antall seksere kastet
	 */
	public void nullStillSeksere(){
	    tellerAvSeksere = 0;
	}

	/**
	 * Henter teller for antall seksere kastet (igjen for å kunne flytte spiller til rute 1 ved 3 seksere på rad)
	 * @return teller for antall seksere kastet
	 */
	public int getTellerAvSeksere(){
	    return tellerAvSeksere;
	}
}
