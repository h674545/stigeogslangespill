package stigeogslangespill.StigeOgSlangeSpill;

import java.util.Random;

public class KastTerning {
	    /**
	     * Instans av Random for å generere tilfeldige tall
	     */
	    private Random random = new Random();

	    /**
	     * Kaster en terning og returnerer et tall mellom 1 og 6
	     * @return tilfeldig tall mellom 1 og 6
	     */
	    public int kast(){
	        return random.nextInt(6) + 1;
	    }   

}
