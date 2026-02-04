package stigeogslangespill.StigeOgSlangeSpill;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

public class SpillerTest {
	
    @Test
    /**
     * Tester at spillerens navn og farge er riktig
     */
    public void testNavnOgFarge() {
        Spiller spiller = new Spiller("TestSpiller", BrikkeFarger.RØD);

        assertEquals(spiller.getNavn(), "TestSpiller");
        assertEquals(spiller.getBrikke().getFarge(), BrikkeFarger.RØD);
        assertFalse(spiller.getNavn().equals("FeilNavn"));
        assertFalse(spiller.getBrikke().getFarge() == BrikkeFarger.BLÅ);
    }

}
