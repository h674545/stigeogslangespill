package stigeogslangespill.StigeOgSlangeSpill;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DatabaseTest {
	
	  public static void main(String[] args) {

	        System.out.println("Starter DB-test...");

	        EntityManagerFactory emf =
	            Persistence.createEntityManagerFactory("StigeOgSlangePU");

	        EntityManager em = emf.createEntityManager();

	        List<stige_slangeEntity> result =
	            em.createQuery(
	                "SELECT t FROM stige_slangeEntity t",
	                stige_slangeEntity.class
	            ).getResultList();

	        System.out.println("Antall slanger/stiger funnet: " + result.size());

	        for (stige_slangeEntity t : result) {
	            System.out.println(
	                "Fra rute " + t.getFraRute() +
	                " til rute " + t.getTilRute()
	            );
	        }

	        em.close();
	        emf.close();

	        System.out.println("DB-test ferdig ");
	    }

}
