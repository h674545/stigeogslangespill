package stigeogslangespill.StigeOgSlangeSpill;

import java.util.List;

public class Main 
{
    public static void main( String[] args )
    {

            Spiller spiller1 = new Spiller("Alice", BrikkeFarger.RØD);
            Spiller spiller2 = new Spiller("Bob", BrikkeFarger.BLÅ);

            Brett brett = new Brett();
            Spill spill = new Spill(List.of(spiller1, spiller2), brett);

            while (!spill.erFerdig()) {
                spill.spillRunde();
                System.out.println("----------------------");
            }
        }
    }
