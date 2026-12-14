public class NonSubscriber extends Passenger{
    private boolean discountCoupon;
    //constructor
    public NonSubscriber(String name, String id, boolean discountCoupon) {
        super(name, id);
        this.discountCoupon =discountCoupon;
    }
    //method

    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaxCapacity() == 0) {
            throw new Exception("Car is full!");
        }
        setReservedCar(car);
        double price = car.getRute().getTripPrice();
        if(discountCoupon)
            setTripCost(price - (price * 0.1));
        else
            setTripCost(price);
    }
    @Override
    public void displayInfo() {
        System.out.println("Passenger Type: Non Subscriber");
        super.displayInfo();
    }
}
