package champollion;

public class ServicePrevu {
	private int volumeCM ;
    private int volumeTD ;
    private int volumeTP;

    public ServicePrevu(int volumeCM,int volumeTD,int volumeTP){
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }
    public int getVolumeCM(){
        return volumeCM;
    }

    public int getVolumeTD(){
        return volumeTD;
    }

    public int getVolumeTP(){
        return volumeTP;
    }

    public int setVolumeCM(){
        this.volumeCM = volumeCM;
    }

    public int setVolumeTD(){
        this.volumeTD = volumeTD;
    }

    public int setVolumeTP(){
        this.volumeTP = volumeTP;
    }
}
