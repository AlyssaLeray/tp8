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

    public List<Intervention> interventionsPlanifiees = new ArrayList<>();

    public Map<UE, ServicePrevu> enseignements = new HashMap<>();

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
        return Math.round(s.getVolumeCM() * 1.5f + s.getVolumeTD() + s.getVolumeTP()*0.75f);
    }

    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        ServicePrevu s = enseignements.get(ue);
        if (s == null) {
            enseignements.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));
        } else {
            s.setVolumeCM(s.getVolumeCM() + volumeCM);
            s.setVolumeTD(s.getVolumeTD() + volumeTD);
            s.setVolumeTP(s.getVolumeTP() + volumeTP);
        }
    }

    public void ajouteIntervention(Intervention inter) {
        if (ResteAPLanifier(inter.matiere, inter.type) < inter.duree) {
            throw new IllegalArgumentException("Service prévu dépassé pour cette UE et ce type");
        }
        inter.intervenant = this;
        interventionsPlanifiees.add(inter);
        inter.matiere.seancesPlanifiees.add(inter);
        inter.lieu.occupations.add(inter);
    }

    public int ResteAPLanifier(UE ue, TypeIntervention type) {
        int prevu = 0;
        int planifie = 0;
        ServicePrevu s = enseignements.get(ue);
        if (s!=null) {
            switch (type) {
                case CM:
                    prevu = s.getVolumeCM();
                    break;
                case TD:
                    prevu = s.getVolumeTD();
                    break;
                default:
                    prevu = s.getVolumeTP();
                    break;
            }
        }
        for (Intervention i : interventionsPlanifiees) {
            if (i.matiere == ue && i.type == type) {
                planifie += i.duree;
            }
        }
        return prevu - planifie;
    }

    public boolean enSousService() {
        return heuresPrevues() < SEUIL_SOUS_SERVICE;
    }
}
