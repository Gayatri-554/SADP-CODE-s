interface Car {
    void assemble();
}

class BasicCar implements Car {
    public void assemble() { System.out.print("Basic Car."); }
}

class CarDecorator implements Car {
    protected Car car;
    CarDecorator(Car car) { this.car = car; }
    public void assemble() { this.car.assemble(); }
}

class SportsCar extends CarDecorator {
    SportsCar(Car car) { super(car); }
    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Sports Car.");
    }
}

class LuxuryCar extends CarDecorator {
    LuxuryCar(Car car) { super(car); }
    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Luxury Car.");
    }
}

public class DecoratorCar {
    public static void main(String[] args) {
        Car sportsCar = new SportsCar(new BasicCar());
        sportsCar.assemble();

        System.out.println("\n*****");

        Car sportsLuxuryCar = new SportsCar(new LuxuryCar(new BasicCar()));
        sportsLuxuryCar.assemble();

        System.out.println("\n*****");

        Car luxuryCar = new LuxuryCar(new BasicCar());
        luxuryCar.assemble();
        System.out.println();
    }
}
