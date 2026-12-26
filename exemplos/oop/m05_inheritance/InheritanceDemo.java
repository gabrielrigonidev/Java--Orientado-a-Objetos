package oop.m05_inheritance;

public class InheritanceDemo {

    public static void main(String[] args) {
        Car car = new Car("FFF3030", "Honda", "Civic", 4);
        Motorcycle moto = new Motorcycle("GHI4E56", "Yamaha", "Fazer", true);
        Truck truck = new Truck("JKL7F89", "Volvo", "FH", 30);

        System.out.println(car);   // println chama toString() automaticamente
        System.out.println(moto);
        System.out.println(truck);

        car.start();    // herdado sem mudança
        moto.start();   // sobrescrito, mas chama super.start()
        moto.wheelie(); // só Motorcycle tem
        truck.attachTrailer();

        // car.wheelie(); // não compila: Car não tem esse método
    }
}
