package champollion;

import java.util.ArrayList;
import java.util.List;

public class UE {
    public String myIntitule;
    public int heuresCM;
    public int heuresTD;
    public int heuresTP;
    public List<Intervention> seancesPlanifiees = new ArrayList<>();

    public UE(String intitule, int heuresCM, int heuresTD, int heuresTP) {
        UE.this.myIntitule = intitule;
        this.heuresCM = heuresCM;
        this.heuresTD = heuresTD;
        this.heuresTP = heuresTP;
    }
    public UE(String intitule){
        myIntitule = intitule;
    }

    public String getIntitule() {
        return myIntitule;
    }

}
