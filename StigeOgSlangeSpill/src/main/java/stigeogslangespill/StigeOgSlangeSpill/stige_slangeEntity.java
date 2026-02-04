package stigeogslangespill.StigeOgSlangeSpill;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "slangerogstiger", schema = "stige_slange")
public class stige_slangeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fra_rute")
    private int fraRute;

    @Column(name = "til_rute")
    private int tilRute;

    public int getFraRute() {
        return fraRute;
    }

    public int getTilRute() {
        return tilRute;
    }
}