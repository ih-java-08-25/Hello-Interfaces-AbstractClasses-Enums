package enumclass.coffee;

public class Main {
    public static void main(String[] args) {
        CoffeeSize userOrder = null;

        switch (userOrder) {
            case SMALL -> System.out.println("Small coffee, you will sleep tonight");
            case MEDIUM -> System.out.println("Okay, you love coffee, right?");
            case LARGE -> System.out.println("Someone's going to be up all night");
            case null -> System.out.println("You don't have an order, sorry");
        }

        if (userOrder != null) {
            System.out.println("The price is " + userOrder.getPrice());
        }
    }
}
