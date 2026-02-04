package stigeogslangespill.StigeOgSlangeSpill;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.jupiter.api.Test;

public class BrikkeTest {
	
    @Test
    public void testFarge() {
        Brikke brikke = new Brikke(BrikkeFarger.RØD);
        assertEquals(brikke.getFarge(), BrikkeFarger.RØD);
        assertFalse(brikke.getFarge() == BrikkeFarger.BLÅ);
    }

    @Test
    public void testFlytt() {
        Brikke brikke = new Brikke(BrikkeFarger.GRØNN);
        assertEquals(brikke.getPosisjon(), 1);
        brikke.flytt(5);
        assertEquals(brikke.getPosisjon(), 6);
        brikke.flytt(10);
        assertEquals(brikke.getPosisjon(), 16);
        brikke.flytt(1); 
        assertEquals(brikke.getPosisjon(), 17);

}

@Test
public void testNullStill() {
    Brikke brikke = new Brikke(BrikkeFarger.GUL);
    brikke.flytt(20);
    assertEquals(brikke.getPosisjon(), 21);
    brikke.nullStill();
    assertEquals(brikke.getPosisjon(), 1);
}

}
