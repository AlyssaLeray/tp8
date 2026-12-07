package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son
 * adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private static final int SEUIL_SOUS_SERVICE = 192;

    private List<Intervention> interventionsPlanifiees = new ArrayList<>();

    private Map<UE, ServicePrevu> enseignements = new HashMap<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    public int heuresPrevues() {
        float total = 0;
        for (ServicePrevu s : enseignements.values()) {
            total += s.getVolumeCM() * 1.5f + s.getVolumeTD() + s.getVolumeTP() * 0.75f;
        }
        return Math.round(total);
    }

    public int heuresPrevuesPourUE(UE ue) {
        ServicePrevu s = enseignements.get(ue);
        if (s == null) {
            return 0;
        }
        return Math.round(s.volumeCM * 1.5f + s.volumeTD + s.volumeTP * 0.75f);
    }

    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        ServicePrevu s = enseignements.get(ue);
        if (s == null) {
            enseignements.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));
        } else {
            s.volumeCM += volumeCM;
            s.volumeTD += volumeTD;
            s.volumeTP += volumeTP;
        }
    }

    public void ajouteIntervention(Intervention inter) {
        int prevu = 0;
        ServicePrevu s = enseignements.get(ue);

    }

    public int ResteAPLanifier(UE ue, TypeIntervention type) {

    }

    public boolean enSousService() {
        return heuresPrevues() < SEUIL_SOUS_SERVICE;
    }
}
