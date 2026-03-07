public class Plane extends Vehicle {

    private boolean isFlying;
    private float wingspan;

    public Plane() {

        super();
        this.isFlying = false;
        this.wingspan = 0.0f;
    }

    public Plane(String make, String model, int year, double weight, float wingspan) {
        
        super(make, model, year, weight);
        this.isFlying = false;
        this.wingspan = wingspan;
    }

    public Plane(Plane plane) {
        
        super(plane);
        this.isFlying = false;
        this.wingspan = plane.wingspan;
    }

    public void fly() {

        this.isFlying = true;
    }

    public void land() {

        this.isFlying = false;
        if (this.getTripsSinceMaintenance() > 80) {
            this.setNeedsMaintenance(true);
        } else {
            this.setTripsSinceMaintenance(this.getTripsSinceMaintenance() + 1);
        }
    }

     @Override
    public String toString() {

        return "Make: " + this.getMake() +
            "\nModel: " + this.getModel() +
            "\nYear: " + this.getYear() +
            "\nWeight: " + this.getWeight() +
            "\nWingspan: " + this.wingspan + 
            "\nNeeds Maintenance: " + this.getNeedsMaintenance() +
            "\nTrips since Maintenance: " + this.getTripsSinceMaintenance();
    }
}