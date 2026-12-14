public class Route {
    private String pickupAddress;
    private String destinationAddress;
    private double tripPrice;
    //constructor
    public Route(String pickupAddress, String destinationAddress, double tripPrice) {
        this.pickupAddress = pickupAddress;
        this.destinationAddress = destinationAddress;
        this.tripPrice = tripPrice;
    }
    //setter
    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }

    public void setTripPrice(double tripPrice) {
        this.tripPrice = tripPrice;
    }
    //getter
    public String getPickupAddress() {
        return pickupAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public double getTripPrice() {
        return tripPrice;
    }


}
