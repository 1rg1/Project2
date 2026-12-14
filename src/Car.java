public class Car {
    private String code;
    private Route rute;
    private int maxCapacity;
    //constructor
    public Car(String code, Route rute, int maxCapacity) {
        this.code = code;
        this.rute = rute;
        this.maxCapacity = maxCapacity;
    }
    //setter
    public void setCode(String code) {
        this.code = code;
    }

    public void setRute(Route rute) {
        this.rute = rute;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    //getter
    public String getCode() {
        return code;
    }

    public Route getRute() {
        return rute;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }


}
