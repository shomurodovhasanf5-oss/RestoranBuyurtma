/**
 * Customer - restoran mijozi.
 * Doimiy mijozlar qo'shimcha chegirma oladi.
 */
public class Customer {
    private final int id;
    private final String name;
    private final String phone;
    private final boolean regular; // doimiy mijozmi?

    public Customer(int id, String name, String phone, boolean regular) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.regular = regular;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public boolean isRegular() { return regular; }

    @Override
    public String toString() {
        return name + " (" + phone + ")" + (regular ? " - doimiy mijoz" : "");
    }
}
