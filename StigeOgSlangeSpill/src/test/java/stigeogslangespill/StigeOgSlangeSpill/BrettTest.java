package stigeogslangespill.StigeOgSlangeSpill;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.jupiter.api.Test;

public class BrettTest {
	
	 @Test
	    public void testBrett(){
	        Brett brett = new Brett();
	        assertNotNull(brett);
	        assertEquals(100, brett.getAntallRuter());
	        assertEquals(1, brett.hentNyPosisjon(1));
	        assertEquals(15, brett.hentNyPosisjon(15));
	    }

}
