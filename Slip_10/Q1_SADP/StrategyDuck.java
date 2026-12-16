// Strategy interfaces
interface FlyBehavior   { void fly(); }
interface QuackBehavior { void quack(); }

class FlyWithWings implements FlyBehavior {
    public void fly() { System.out.println("I'm flying!!"); }
}
class FlyNoWay implements FlyBehavior {
    public void fly() { System.out.println("I can't fly"); }
}
class FlyRocketPowered implements FlyBehavior {
    public void fly() { System.out.println("I'm flying with a rocket!"); }
}

class Quack implements QuackBehavior {
    public void quack() { System.out.println("Quack"); }
}
class Squeak implements QuackBehavior {
    public void quack() { System.out.println("Squeak"); }
}
class MuteQuack implements QuackBehavior {
    public void quack() { System.out.println("<< Silence >>"); }
}

abstract class Duck {
    // instance variables that hold the current behaviors
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    abstract void display();

    void performFly()   { flyBehavior.fly(); }
    void performQuack() { quackBehavior.quack(); }
    void swim()         { System.out.println("All ducks float, even decoys!"); }

    void setFlyBehavior(FlyBehavior fb)     { flyBehavior = fb; }
    void setQuackBehavior(QuackBehavior qb) { quackBehavior = qb; }
}

class MallardDuck extends Duck {
    MallardDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }
    void display() { System.out.println("I'm a real Mallard duck"); }
}

class ModelDuck extends Duck {
    ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }
    void display() { System.out.println("I'm a model duck"); }
}

public class StrategyDuck {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.println("\n--- Model duck ---");
        Duck model = new ModelDuck();
        model.display();
        model.performFly();
        System.out.println("Changing behavior at run time (rocket + squeak)...");
        model.setFlyBehavior(new FlyRocketPowered());
        model.setQuackBehavior(new Squeak());
        model.performFly();
        model.performQuack();

        System.out.println("\n--- Mallard made silent ---");
        mallard.setQuackBehavior(new MuteQuack());
        mallard.performQuack();
        mallard.swim();
    }
}
