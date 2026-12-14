/**
 * Food - menyudagi bitta taom.
 */
public class Food {
    private final int id;
    private final String name;
    private final String category;
    private final double price;

    public Food(int id, String name, String category, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Narx musbat bo'lishi kerak");
        }
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("%2d. %-18s %-10s %12s so'm", id, name, category, Main.money(price));
    }
}
