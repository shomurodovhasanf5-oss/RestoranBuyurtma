import java.util.Locale;

/**
 * 39. Restoran buyurtmalarini boshqarish
 *  - Food, Customer, Order klasslari
 *  - Menyu yaratish
 *  - Buyurtma shakllantirish
 *  - Buyurtmaga bir nechta taom qo'shish
 *  - Chegirma va umumiy summani hisoblash
 */
public class Main {

    /** 125000 -> "125 000" ko'rinishida chiqarish. */
    public static String money(double amount) {
        return String.format(Locale.US, "%,.0f", amount).replace(',', ' ');
    }

    public static void main(String[] args) {
        // 1. Menyu yaratish
        Menu menu = new Menu();
        menu.addFood(new Food(1, "Osh", "Taom", 45_000));
        menu.addFood(new Food(2, "Lag'mon", "Taom", 38_000));
        menu.addFood(new Food(3, "Manti", "Taom", 35_000));
        menu.addFood(new Food(4, "Shashlik", "Taom", 25_000));
        menu.addFood(new Food(5, "Achchiq-chuchuk", "Salat", 15_000));
        menu.addFood(new Food(6, "Non", "Non", 5_000));
        menu.addFood(new Food(7, "Ko'k choy", "Ichimlik", 8_000));
        menu.addFood(new Food(8, "Kola 1L", "Ichimlik", 14_000));
        menu.print();

        // 2. Mijozlar
        Customer ali = new Customer(1, "Alisher Karimov", "+998 90 123 45 67", true);
        Customer dilnoza = new Customer(2, "Dilnoza Rahimova", "+998 93 765 43 21", false);

        // 3. Birinchi buyurtma: doimiy mijoz, katta buyurtma
        Order order1 = new Order(ali);
        order1.addFood(menu.findById(1), 3);   // Osh x3
        order1.addFood(menu.findById(4), 4);   // Shashlik x4
        order1.addFood(menu.findById(5), 2);   // Salat x2
        order1.addFood(menu.findById(6), 3);   // Non x3
        order1.addFood(menu.findById(7), 2);   // Choy x2
        order1.addFood(menu.findById(6), 1);   // yana 1 ta non -> jami 4 ta
        order1.printReceipt();

        // 4. Ikkinchi buyurtma: oddiy mijoz, kichik buyurtma
        Order order2 = new Order(dilnoza);
        order2.addFood(menu.findById(2), 1);   // Lag'mon
        order2.addFood(menu.findById(3), 2);   // Manti x2
        order2.addFood(menu.findById(8), 1);   // Kola
        order2.printReceipt();

        // 5. Xatoni tekshirish: menyuda yo'q taom
        try {
            order2.addFood(menu.findById(15), 1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nXato: " + e.getMessage());
        }
    }
}
