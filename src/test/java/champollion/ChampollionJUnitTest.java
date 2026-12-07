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

    // ---------- heuresPrevues / heuresPrevuesPourUE ----------

    @Test
    public void testHeuresPrevuesPourUESansService() {
        assertEquals(0, untel.heuresPrevuesPourUE(uml),
            "Une UE sans enseignement doit donner 0 heures prévues");
    }

    @Test
    public void testHeuresPrevuesPlusieursUE() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteEnseignement(java, 10, 0, 20); // 15 + 15 = 30

        assertEquals(10, untel.heuresPrevuesPourUE(uml));
        assertEquals(30, untel.heuresPrevuesPourUE(java));
        assertEquals(40, untel.heuresPrevues(),
            "Le total doit cumuler toutes les UE");
    }

    @Test
    public void testCoefficientsEquivalentTD() {
        untel.ajouteEnseignement(uml, 2, 0, 0);
        assertEquals(3, untel.heuresPrevues(), "2h de CM = 3h équivalent TD");

        untel.ajouteEnseignement(java, 0, 0, 4);
        assertEquals(6, untel.heuresPrevues(), "4h de TP = 3h équivalent TD");
    }

    @Test
    public void testArrondi() {
        untel.ajouteEnseignement(uml, 1, 0, 0); // 1,5 -> 2
        assertEquals(2, untel.heuresPrevues());
        assertEquals(2, untel.heuresPrevuesPourUE(uml));
    }

    // ---------- enSousService ----------

    @Test
    public void testSousService() {
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService(), "191h : l'enseignant est en sous-service");

        untel.ajouteEnseignement(java, 0, 1, 0);
        assertFalse(untel.enSousService(), "192h : pas de sous-service");
    }

    @Test
    public void testSansServiceEstEnSousService() {
        assertTrue(untel.enSousService());
    }

    // ---------- resteAPlanifier ----------

    @Test
    public void testResteAPlanifierSansIntervention() {
        untel.ajouteEnseignement(uml, 10, 20, 30);

        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));
    }

    @Test
    public void testResteAPlanifierUESansService() {
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TP));
    }

    // ---------- ajouteIntervention ----------

    @Test
    public void testAjouteIntervention() {
        untel.ajouteEnseignement(uml, 10, 20, 30);
        Intervention i = new Intervention(salle, uml, TypeIntervention.TD, new Date(), 5);
        untel.ajouteIntervention(i);

        assertEquals(15, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM),
            "Les autres types ne doivent pas changer");
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));
    }

    @Test
    public void testAjouteInterventionMetAJourLesAssociations() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention i = new Intervention(salle, uml, TypeIntervention.TD, new Date(), 2);
        untel.ajouteIntervention(i);

        assertSame(untel, i.intervenant);
        assertTrue(untel.interventionsPlanifiees.contains(i));
        assertTrue(uml.seancesPlanifiees.contains(i));
        assertTrue(salle.occupations.contains(i));
    }

    @Test
    public void testInterventionAutreUEIgnoree() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteEnseignement(java, 0, 10, 0);
        untel.ajouteIntervention(new Intervention(salle, java, TypeIntervention.TD, new Date(), 4));

        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(6, untel.resteAPlanifier(java, TypeIntervention.TD));
    }

    @Test
    public void testInterventionJusquAuMaximumAutorisee() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteIntervention(new Intervention(salle, uml, TypeIntervention.TD, new Date(), 10));

        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));
    }

    // ---------- exceptions : service prévu dépassé ----------

    @Test
    public void testInterventionTropLongueCM() {
        untel.ajouteEnseignement(uml, 2, 0, 0);
        Intervention i = new Intervention(salle, uml, TypeIntervention.CM, new Date(), 3);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
        assertTrue(untel.interventionsPlanifiees.isEmpty(),
            "Une intervention refusée ne doit pas être enregistrée");
    }

    @Test
    public void testInterventionTropLongueTD() {
        untel.ajouteEnseignement(uml, 0, 2, 0);
        Intervention i = new Intervention(salle, uml, TypeIntervention.TD, new Date(), 3);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
    }

    @Test
    public void testInterventionTropLongueTP() {
        untel.ajouteEnseignement(uml, 0, 0, 2);
        Intervention i = new Intervention(salle, uml, TypeIntervention.TP, new Date(), 3);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
    }

    @Test
    public void testInterventionsCumuleesDepassentLeService() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteIntervention(new Intervention(salle, uml, TypeIntervention.TD, new Date(), 8));
        Intervention i2 = new Intervention(salle, uml, TypeIntervention.TD, new Date(), 3);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i2));
        assertEquals(2, untel.resteAPlanifier(uml, TypeIntervention.TD),
            "Le reste à planifier ne doit pas changer après un refus");
    }

    @Test
    public void testInterventionSansServicePrevu() {
        Intervention i = new Intervention(salle, uml, TypeIntervention.CM, new Date(), 1);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
    }

    @Test
    public void testInterventionTypeSansVolumePrevu() {
        untel.ajouteEnseignement(uml, 0, 10, 0); // service en TD seulement
        Intervention i = new Intervention(salle, uml, TypeIntervention.CM, new Date(), 1);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i));
    }
}
