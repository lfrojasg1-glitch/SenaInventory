import java.util.ArrayList;
import java.util.List;

public class SenaInventory {
    private List<Product> products;

    public SenaInventory() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public double calculateTotalInventoryValue() {
        double total = 0;
        for (Product p : products) {
            total += p.calculateTotalValue();
        }
        return total;
    }
}