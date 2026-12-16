package Classes;

public class Equipment {
    public int id;
    public String name;
    public int quantity; // Renamed from quantityAvailable to match frame usage

    public Equipment(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public boolean isAvailable(int qty) {
        return this.quantity >= qty;
    }

    @Override
    public String toString() {
        return name;
    }
}
