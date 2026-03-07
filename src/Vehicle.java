//package vehicletest;

public class Vehicle {

    private String make;
    private String model;
    private int year;
    private double weight;

    private boolean needsMaintenance;
    private int tripsSinceMaintenance;

    public Vehicle() {
        
        this.make = "Unknown";
        this.model = "Unknown";
        this.year = 0;
        this.weight = 0.0;

        this.needsMaintenance = false;
        this.tripsSinceMaintenance = 0;
    }

    public Vehicle(String make, String model, int year, double weight) {
        
        this.make = make;
        this.model = model;
        this.year = year;
        this.weight = weight;

        this.needsMaintenance = false;
        this.tripsSinceMaintenance = 0;
    }

    public Vehicle(Vehicle vehicle) {
        
        this.make = vehicle.make;
        this.model = vehicle.model;
        this.year = vehicle.year;
        this.weight = vehicle.weight;

        this.needsMaintenance = false;
        this.tripsSinceMaintenance = 0;
    }

    public void setMake(String make) {
        
        this.make = make;
    }

    public String getMake() {
        
        return this.make;
    }

    public void setModel(String model) {
        
        this.model = model;
    }

    public String getModel() {
        
        return this.model;
    }

    public void setYear(int year) {
        
        this.year = year;
    }

    public int getYear() {
        
        return this.year;
    }

    public void setWeight(double weight) {
        
        this.weight = weight;
    }

    public double getWeight() {
        
        return this.weight;
    }

    public void setNeedsMaintenance(boolean needsMaintenance) {
        
        this.needsMaintenance = needsMaintenance;
    }

    public boolean getNeedsMaintenance() {
        
        return this.needsMaintenance;
    }

     public void setTripsSinceMaintenance(int tripsSinceMaintenance) {
        
        this.tripsSinceMaintenance = tripsSinceMaintenance;
    }

    public int getTripsSinceMaintenance() {
        
        return this.tripsSinceMaintenance;
    }

    public void repair() {

        this.tripsSinceMaintenance = 0;
        this.needsMaintenance = false;
    }

    @Override
    public String toString() {

        return "Make: " + this.make +
            "\nModel: " + this.model +
            "\nYear: " + this.year +
            "\nWeight: " + this.weight +
            "\nNeeds Maintenance: " + this.needsMaintenance +
            "\nTrips since Maintenance: " + this.tripsSinceMaintenance;
    }

}