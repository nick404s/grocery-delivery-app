package cs6310.group40.groceryexpress.domain;

public class Pilot extends User{

    private final String taxID;
    private final String licenseID;
    private int experience;
    private int droneID;

    public Pilot(String account, String firstName, String lastName, String phone, String taxID, String licenseID, int experience) {
        super(account, firstName, lastName, phone);
        this.taxID = taxID;
        this.licenseID = licenseID;
        this.experience = experience;
    }


    public String getLicenseID() {
        return licenseID;
    }

    public void controlDrone(int droneID){
        this.droneID = droneID;
    }

    public int getDroneID() {
        return droneID;
    }

    public void setDroneID(int droneID) {
        this.droneID = droneID;
    }

    public void addSuccessDelivery(){
        experience++;
    }

    @Override
    public String toString() {
        return super.toString() +
                ",taxID:" + taxID +
                ",licenseID:" + licenseID +
                ",experience:" + experience;
    }

}
