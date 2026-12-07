package champollion;

import java.util.Date;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
    Enseignant untel;
    UE uml, java;
    Salle salle;

    @BeforeEach
    public void setUp() {
        untel = new Enseignant("untel", "untel@gmail.com");
        uml = new UE("UML");
        java = new UE("Programmation en java");
        salle = new Salle("B13", 30);
    }

    @Test
    public void testNouvelEnseignantSansService() {
        assertEquals(0, untel.heuresPrevues(),
            "Un nouvel enseignant doit avoir 0 heures prévues");
    }

    @Test
    public void testAjouteHeures() {
        // 10h TD pour UML
        untel.ajouteEnseignement(uml, 0, 10, 0);

        assertEquals(10, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

        // 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);

        assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");
    }


    @Test
    public void testEquivalentTD() {
        untel.ajouteEnseignement(uml, 1, 1, 1); // 1,5 + 1 + 0,75 = 3,25 -> 3
        assertEquals(3, untel.heuresPrevues());
    }

    @Test
    public void testHeuresPrevuesPourUESansService() {
        // L'enseignant n'a aucun service prévu pour cette UE
        assertEquals(0, untel.heuresPrevuesPourUE(uml));
    }

    @Test
    public void testSousService() {
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService());

        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());
    }

    @Test
    public void testResteAPlanifier() {
        untel.ajouteEnseignement(uml, 10, 20, 30);
        untel.ajouteIntervention(new Intervention(new Date(), 5, uml, salle, TypeIntervention.TD, untel));

        assertEquals(10, untel.ResteAPLanifier(uml, TypeIntervention.CM));
        assertEquals(15, untel.ResteAPLanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.ResteAPLanifier(uml, TypeIntervention.TP));
        assertEquals(0, untel.ResteAPLanifier(java, TypeIntervention.TD)); // UE sans service
    }

    @Test
    public void testInterventionTropLongue() {
        untel.ajouteEnseignement(uml, 0, 2, 0);
        Intervention i = new Intervention(new Date(), 3, uml, salle, TypeIntervention.TD,untel);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
    }
}
