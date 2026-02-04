package stigeogslangespill.StigeOgSlangeSpill;

public class Brikke {
	
    private BrikkeFarger farge;
    private int posisjon = 1;

    public Brikke(BrikkeFarger farge) {
        this.farge = farge;
    }

    public BrikkeFarger getFarge() {
        return farge;
    }

    public int getPosisjon() {
        return posisjon;
    }

    public void setFarge(BrikkeFarger farge) {
        this.farge = farge;
    }

    public void flytt(int steg){
       int nyPosisjon = posisjon + steg;
        if(nyPosisjon <= 100){
            posisjon = nyPosisjon;
        }
    }

    public void nullStill(){
        posisjon = 1;
    }

    public void setPosisjon(int nyPosisjon) {
        this.posisjon = nyPosisjon;
    }
}
