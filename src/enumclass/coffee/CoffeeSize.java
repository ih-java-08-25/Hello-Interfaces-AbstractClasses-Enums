package enumclass.coffee;

public enum CoffeeSize {
    SMALL(1.5), MEDIUM(2.3), LARGE(2.7);

    private double price;

    CoffeeSize(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
