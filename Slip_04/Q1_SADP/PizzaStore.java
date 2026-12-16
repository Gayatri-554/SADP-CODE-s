import java.util.ArrayList;

// Product
abstract class Pizza {
    String name;
    String dough;
    String sauce;
    ArrayList<String> toppings = new ArrayList<>();

    void prepare() {
        System.out.println("Preparing " + name);
        System.out.println("Tossing " + dough + "...");
        System.out.println("Adding " + sauce + "...");
        System.out.println("Adding toppings:");
        for (String t : toppings) System.out.println("    " + t);
    }

    void bake() { System.out.println("Bake for 25 minutes at 350"); }
    void cut()  { System.out.println("Cutting the pizza into diagonal slices"); }
    void box()  { System.out.println("Place pizza in official PizzaStore box"); }
    String getName() { return name; }
}

class NYStyleCheesePizza extends Pizza {
    NYStyleCheesePizza() {
        name = "NY Style Sauce and Cheese Pizza";
        dough = "Thin Crust Dough";
        sauce = "Marinara Sauce";
        toppings.add("Grated Reggiano Cheese");
    }
}

class NYStyleVeggiePizza extends Pizza {
    NYStyleVeggiePizza() {
        name = "NY Style Veggie Pizza";
        dough = "Thin Crust Dough";
        sauce = "Marinara Sauce";
        toppings.add("Grated Reggiano Cheese");
        toppings.add("Garlic");
        toppings.add("Onion");
        toppings.add("Mushrooms");
    }
}

class ChicagoStyleCheesePizza extends Pizza {
    ChicagoStyleCheesePizza() {
        name = "Chicago Style Deep Dish Cheese Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";
        toppings.add("Shredded Mozzarella Cheese");
    }

    @Override
    void cut() { System.out.println("Cutting the pizza into square slices"); }
}

class ChicagoStyleVeggiePizza extends Pizza {
    ChicagoStyleVeggiePizza() {
        name = "Chicago Deep Dish Veggie Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";
        toppings.add("Shredded Mozzarella Cheese");
        toppings.add("Black Olives");
        toppings.add("Spinach");
    }

    @Override
    void cut() { System.out.println("Cutting the pizza into square slices"); }
}

// Creator
abstract class PizzaStoreCreator {
    abstract Pizza createPizza(String type);   // the factory method

    Pizza orderPizza(String type) {
        Pizza pizza = createPizza(type);
        System.out.println("--- Making a " + pizza.getName() + " ---");
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }
}

class NYPizzaStore extends PizzaStoreCreator {
    Pizza createPizza(String type) {
        if (type.equals("cheese")) return new NYStyleCheesePizza();
        if (type.equals("veggie")) return new NYStyleVeggiePizza();
        throw new IllegalArgumentException("Unknown pizza type: " + type);
    }
}

class ChicagoPizzaStore extends PizzaStoreCreator {
    Pizza createPizza(String type) {
        if (type.equals("cheese")) return new ChicagoStyleCheesePizza();
        if (type.equals("veggie")) return new ChicagoStyleVeggiePizza();
        throw new IllegalArgumentException("Unknown pizza type: " + type);
    }
}

public class PizzaStore {
    public static void main(String[] args) {
        PizzaStoreCreator nyStore = new NYPizzaStore();
        PizzaStoreCreator chicagoStore = new ChicagoPizzaStore();

        Pizza pizza = nyStore.orderPizza("cheese");
        System.out.println("Ethan ordered a " + pizza.getName() + "\n");

        pizza = chicagoStore.orderPizza("cheese");
        System.out.println("Joel ordered a " + pizza.getName() + "\n");

        pizza = nyStore.orderPizza("veggie");
        System.out.println("Ethan ordered a " + pizza.getName() + "\n");

        pizza = chicagoStore.orderPizza("veggie");
        System.out.println("Joel ordered a " + pizza.getName());
    }
}
