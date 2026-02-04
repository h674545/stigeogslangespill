package stigeogslangespill.StigeOgSlangeSpill;

import java.util.HashMap;
import java.util.Map;

public class Brett {

	    private static final int maksRuter = 100;

	    // key = start, value = slutt (slange eller stige)
	    private Map<Integer, Integer> slangestigeflytt = new HashMap<>();

	    public Brett() {
	        // Stiger
	        slangestigeflytt.put(2, 23);
	        slangestigeflytt.put(6, 45);
	        slangestigeflytt.put(54, 72);
	        slangestigeflytt.put(59, 96);

	        // Slanger
	        slangestigeflytt.put(43, 17);
	        slangestigeflytt.put(50, 5);
	        slangestigeflytt.put(56, 8);
	        slangestigeflytt.put(75, 15);
	        slangestigeflytt.put(84, 58);
	        slangestigeflytt.put(87, 49);
	        slangestigeflytt.put(98, 40);
	    }

	    public int hentNyPosisjon(int posisjon) {
	        if (slangestigeflytt.containsKey(posisjon)) {
	            return slangestigeflytt.get(posisjon);
	        }
	        return posisjon;
	    }

	    public int getAntallRuter() {
	        return maksRuter;
	    }

	    public boolean erSisteRute(int posisjon) {
	        return posisjon == maksRuter;
	    }
	}
