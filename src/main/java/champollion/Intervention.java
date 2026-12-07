package champollion;

import main.Salle;

public class Intervention {
    public date Date;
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
