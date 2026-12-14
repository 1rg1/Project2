//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Route r1 = new Route("Al Olaya","Al Malqa", 100);
    Route r2 = new Route("Al Yasmin","Al Narjis", 80);

    Car c1 = new Car("C101", r1, 4);
    Car c2 = new Car("C102", r2, 0);

    Passenger[] passengers = new Passenger[2];

    passengers[0] = new Subscriber("Sara", "101");
    passengers[1] = new NonSubscriber("Nora", "102", true);

    Car[] cars = {c1,c2};

    for(int i=0; i< passengers.length; i++){
        try{
            passengers[i].reserveCar(cars[i]);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        passengers[i].displayInfo();
        System.out.println("--------------------");
    }
}
