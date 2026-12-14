public abstract class Passenger {
    private String name;
    private String id;
    private Car reservedCar;
    private double tripCost;
    //constructor
    public Passenger(String name, String id) {
        this.name = name;
        this.id = id;
    }
    //setter
    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setReservedCar(Car reservedCar) {
        this.reservedCar = reservedCar;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }
    //getter
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public Car getReservedCar() {
        return reservedCar;
    }

    public double getTripCost() {
        return tripCost;
    }
    //method
    public abstract void reserveCar(Car car) throws Exception;
    public void displayInfo(){
        System.out.println("Name: "+ name);
        System.out.println("ID: "+ id);

        if(reservedCar != null){
            System.out.println("Car Code: "+ reservedCar.getCode());
            System.out.println("Route Price: "+ reservedCar.getRute().getTripPrice());
            System.out.println("Trip Cost: "+ tripCost);
        }
        else{
            System.out.println("No reserved car");
        }
    }
}
