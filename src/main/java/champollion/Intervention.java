package champollion;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Intervention {
    public Date debut;
    public int duree;
    public boolean annulee = false;
    private int heureDebut;

    public UE matiere;
    public Salle lieu;
    public TypeIntervention type;
    public Enseignant intervenant;

    public Intervention(Date debut, int duree, UE matiere, Salle lieu,
            TypeIntervention type, Enseignant intervenant) {
        this.debut = debut;
        this.duree = duree;
        this.matiere = matiere;
        this.lieu = lieu;
        this.type = type;
        this.intervenant = intervenant;
    }
}
