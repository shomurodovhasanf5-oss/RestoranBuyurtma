import java.util.ArrayList;
import java.util.List;

/**
 * Menu - restoran menyusi (taomlar ro'yxati).
 */
public class Menu {
    private final List<Food> foods = new ArrayList<>();

    public void addFood(Food food) {
        foods.add(food);
    }

    public Food findById(int id) {
        for (Food f : foods) {
            if (f.getId() == id) {
                return f;
            }
        }
        throw new IllegalArgumentException("Menyuda " + id + "-raqamli taom yo'q");
    }

    public void print() {
        System.out.println("=============== RESTORAN MENYUSI ===============");
        for (Food f : foods) {
            System.out.println(f);
        }
        System.out.println("================================================");
    }
}
