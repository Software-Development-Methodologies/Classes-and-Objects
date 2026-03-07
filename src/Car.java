//package vehicletest;

public class Car extends Vehicle {

    private boolean isDriving;
    private int horsepower;

    public Car() {
        
        super();
        this.isDriving = false;
        this.horsepower = 0;
    }

    public Car(String make, String model, int year, double weight, int horsepower) {
        
        super(make, model, year, weight);
        this.isDriving = false;
        this.horsepower = horsepower;
    }

    public Car(Car car) {
        
        super(car);
        this.isDriving = false;
        this.horsepower = car.horsepower;
    }

    public void drive() {

        this.isDriving = true;
    }

    public void stop() {

        this.isDriving = false;
        if (this.getTripsSinceMaintenance() > 100) {
            this.setNeedsMaintenance(true);
            this.setTripsSinceMaintenance(this.getTripsSinceMaintenance() + 1);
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
            "\nHorsepower: " + this.horsepower + 
            "\nNeeds Maintenance: " + this.getNeedsMaintenance() +
            "\nTrips since Maintenance: " + this.getTripsSinceMaintenance();
    }

}


