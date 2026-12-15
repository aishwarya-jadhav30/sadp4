import java.util.ArrayList;
import java.util.List;

// Concrete Creator for Chicago-style pizzas
class ChicagoPizzaStore extends PizzaStore {
    @Override
    protected Pizza createPizza(String type) {
        if ("cheese".equalsIgnoreCase(type)) {
            return new ChicagoStyleCheesePizza();
        } else if ("veggie".equalsIgnoreCase(type)) {
            return new ChicagoStyleVeggiePizza();
        }
        return null;
    }
}

// Concrete Product
class ChicagoStyleCheesePizza extends Pizza {
    public ChicagoStyleCheesePizza() {
        name = "Chicago Style Deep Dish Cheese Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";
        toppings.add("Shredded Mozzarella Cheese");
    }

    @Override
    public void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}

// Concrete Product
class ChicagoStyleVeggiePizza extends Pizza {
    public ChicagoStyleVeggiePizza() {
        name = "Chicago Deep Dish Veggie Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";
        toppings.add("Black Olives");
        toppings.add("Spinach");
        toppings.add("Eggplant");
    }

    @Override
    public void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}

// Concrete Creator for NY-style pizzas
class NYPizzaStore extends PizzaStore {
    @Override
    protected Pizza createPizza(String type) {
        if ("cheese".equalsIgnoreCase(type)) {
            return new NyStyleCheesePizza();
        } else if ("veggie".equalsIgnoreCase(type)) {
            return new NyStyleVeggiePizza();
        }
        return null;
    }
}

// Concrete Product
class NyStyleCheesePizza extends Pizza {
    public NyStyleCheesePizza() {
        name = "NY Style Sauce and Cheese Pizza";
        dough = "Thin Crust Dough";
        sauce = "Marinara Sauce";
        toppings.add("Grated Reggiano Cheese");
    }
}

// Concrete Product
class NyStyleVeggiePizza extends Pizza {
    public NyStyleVeggiePizza() {
        name = "NY Style Veggie Pizza";
        dough = "Thin Crust Dough";
        sauce = "Marinara Sauce";
        toppings.add("Mushrooms");
        toppings.add("Onions");
        toppings.add("Red Peppers");
    }
}

// Abstract Product
abstract class Pizza {
    protected String name;
    protected String dough;
    protected String sauce;
    protected List<String> toppings = new ArrayList<>();

    public void prepare() {
        System.out.println("Preparing " + name);
        System.out.println("Tossing dough: " + dough);
        System.out.println("Adding sauce: " + sauce);
        System.out.println("Adding toppings: " + String.join(", ", toppings));
    }

    public void Bake() {
        System.out.println("Bake for 25 minutes at 350");
    }

    public void cut() {
        System.out.println("Cutting the pizza into diagonal slices");
    }

    public void box() {
        System.out.println("Place pizza in official PizzaStore box");
    }

    public String getName() {
        return name;
    }
}

// Abstract Creator declaring the Factory Method createPizza()
abstract class PizzaStore {

    public Pizza orederPizza(String type) {
        Pizza pizza = createPizza(type);
        if (pizza == null) {
            System.out.println("Sorry, unknown pizza type: " + type);
            return null;
        }
        pizza.prepare();
        pizza.Bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }

    // Factory Method
    protected abstract Pizza createPizza(String type);
}

// Client / Demo class for Factory Method Pizza Store
public class PizzaTestDrive {
    public static void main(String[] args) {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        System.out.println("--- Ordering NY Cheese Pizza ---");
        Pizza pizza = nyStore.orederPizza("cheese");
        System.out.println("Ethan ordered a " + pizza.getName() + "\n");

        System.out.println("--- Ordering Chicago Cheese Pizza ---");
        pizza = chicagoStore.orederPizza("cheese");
        System.out.println("Joel ordered a " + pizza.getName() + "\n");

        System.out.println("--- Ordering NY Veggie Pizza ---");
        pizza = nyStore.orederPizza("veggie");
        System.out.println("Maya ordered a " + pizza.getName());
    }
}
