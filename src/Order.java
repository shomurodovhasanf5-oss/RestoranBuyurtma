import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Order - mijoz buyurtmasi.
 * Bir nechta taom qo'shish, chegirma va umumiy summani hisoblash.
 */
public class Order {
    private static int counter = 1;

    private final int orderId;
    private final Customer customer;
    // taom -> soni (bir xil taom qayta qo'shilsa soni oshadi)
    private final Map<Food, Integer> items = new LinkedHashMap<>();

    public static final double REGULAR_DISCOUNT = 10;  // doimiy mijozga 10%
    public static final double BIG_ORDER_LIMIT = 200_000;
    public static final double BIG_ORDER_DISCOUNT = 5; // 200 000 dan oshsa +5%

    public Order(Customer customer) {
        this.orderId = counter++;
        this.customer = customer;
    }

    /** Buyurtmaga taom qo'shish. */
    public void addFood(Food food, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Soni 1 dan kam bo'lmasligi kerak");
        }
        items.merge(food, quantity, Integer::sum);
    }

    /** Chegirmasiz summa. */
    public double getSubtotal() {
        double sum = 0;
        for (Map.Entry<Food, Integer> e : items.entrySet()) {
            sum += e.getKey().getPrice() * e.getValue();
        }
        return sum;
    }

    /** Chegirma foizi. */
    public double getDiscountPercent() {
        double percent = 0;
        if (customer.isRegular()) {
            percent += REGULAR_DISCOUNT;
        }
        if (getSubtotal() > BIG_ORDER_LIMIT) {
            percent += BIG_ORDER_DISCOUNT;
        }
        return percent;
    }

    /** Chegirma summasi. */
    public double getDiscountAmount() {
        return getSubtotal() * getDiscountPercent() / 100;
    }

    /** To'lanadigan umumiy summa. */
    public double getTotal() {
        return getSubtotal() - getDiscountAmount();
    }

    /** Chekni chiqarish. */
    public void printReceipt() {
        System.out.println();
        System.out.println("------------- BUYURTMA #" + orderId + " -------------");
        System.out.println("Mijoz: " + customer);
        System.out.println("------------------------------------------");
        for (Map.Entry<Food, Integer> e : items.entrySet()) {
            Food f = e.getKey();
            int qty = e.getValue();
            System.out.printf("%-18s %2d x %9s = %10s%n",
                    f.getName(), qty, Main.money(f.getPrice()), Main.money(f.getPrice() * qty));
        }
        System.out.println("------------------------------------------");
        String discountLabel = String.format("Chegirma (%.0f%%):", getDiscountPercent());
        System.out.printf("%-20s%18s so'm%n", "Summa:", Main.money(getSubtotal()));
        System.out.printf("%-20s%18s so'm%n", discountLabel, Main.money(getDiscountAmount()));
        System.out.printf("%-20s%18s so'm%n", "JAMI TO'LOV:", Main.money(getTotal()));
        System.out.println("------------------------------------------");
    }
}
