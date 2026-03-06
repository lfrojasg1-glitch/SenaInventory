public class Product {
    private String id;
    private String name;
    private int quantity;
    private double unitPrice;

    public Product(String id, String name, int quantity, double unitPrice) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    public void setQuantity(int quantity) {
        if (quantity >= 0) this.quantity = quantity;
    }

    public double calculateTotalValue() {
        return this.quantity * this.unitPrice;
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Item: %-20s | Cant: %3d | Valor: $%.2f",
                id, name, quantity, calculateTotalValue());
    }
}