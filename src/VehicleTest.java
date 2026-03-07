//package vehicletest;

public class VehicleTest {

    public static void main(String[] args) {

        Car car1 = new Car("Toyota",
                            "Yaris",
                            2004,
                            101.5,
                            150);
        Car car2 = new Car("Toyota",
                            "Aygo",
                            2014,
                            89.5,
                            110);
        Car car3 = new Car(car1);
        Plane plane1 = new Plane("Boeing",
                                "A07",
                                1999,
                                1000.9,
                                187.5f);
        Plane plane2 = new Plane("Airbus",
                                "B-345",
                                2013,
                                5500.5,
                                301.5f);
        Plane plane3 = new Plane(plane1);
        int i;

        System.out.println("---------Before Driving---------");
        System.out.println(car1.toString());
        System.out.println("\n------------");
        System.out.println(car2.toString());
        System.out.println("\n------------");
        System.out.println(car3.toString());

        for (i = 0; i < 10; i++) {
            car1.drive();
            car1.stop();
        }
        for (i = 0; i < 50; i++) {
            car2.drive();
            car2.stop();
        }
        for (i = 0; i < 110; i++) {
            car3.drive();
            car3.stop();
        }

        System.out.println("\n---------After Driving---------");
        System.out.println(car1.toString());
        System.out.println("\n------------");
        System.out.println(car2.toString());
        System.out.println("\n------------");
        System.out.println(car3.toString());

        car3.repair();
        System.out.println("\n---------After repair---------");
        System.out.println(car3.toString());

        System.out.println("\n********************************************************\n");

        System.out.println("---------Before Flying---------");
        System.out.println(plane1.toString());
        System.out.println("\n------------");
        System.out.println(plane2.toString());
        System.out.println("\n------------");
        System.out.println(plane3.toString());
        System.out.println("\n");

        for (i = 0; i < 10; i++) {
            
            plane1.fly();
            plane1.land();
            if (plane1.getTripsSinceMaintenance() > 80) {
                System.out.println(plane1.getMake() + " Needs Maintenance!!!");
                break;
            }
        }
        for (i = 0; i < 50; i++) {
            
            plane2.fly();
            plane2.land();
            if (plane2.getTripsSinceMaintenance() > 80) {
                System.out.println(plane2.getMake() + " Needs Maintenance!!!");
                break;
            }
        }
        for (i = 0; i < 85; i++) {
            
            plane3.fly();
            plane3.land();
            if (plane3.getTripsSinceMaintenance() > 80) {
                System.out.println(plane3.getMake() + " Needs Maintenance!!!");
                break;
            }
        }

        System.out.println("\n---------After Flying---------");
        System.out.println(plane1.toString());
        System.out.println("\n------------");
        System.out.println(plane2.toString());
        System.out.println("\n------------");
        System.out.println(plane3.toString());

        plane3.repair();
        System.out.println("\n---------After repair---------");
        System.out.println(plane3.toString());
    }
}