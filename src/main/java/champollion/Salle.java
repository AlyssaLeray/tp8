package champollion ;

import java.util.ArrayList;
import java.util.List;

public class Salle {
    public String intitule;
    public int capacite;

    public List<Intervention> occupations = new ArrayList<>();

    public Salle(String intitule, int capacite) {
        this.intitule = intitule;
        this.capacite = capacite;
    }
}
