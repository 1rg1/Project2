public class Subscriber extends Passenger {

    //constructor
    public Subscriber(String name, String id) {
        super(name, id);
    }

    //method
    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaxCapacity() == 0) {
            throw new Exception("Car is full!");
        }
        setReservedCar(car);
        double price = car.getRute().getTripPrice();
        setTripCost(price - (price * 0.5));
    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger Type: Subscriber");
        super.displayInfo();
    }
}