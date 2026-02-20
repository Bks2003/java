import java.util.HashMap;
import java.util.Map;

public class InMemoryInventoryService implements InventoryService {
    private Map<Integer, Product> products = new HashMap<>();
    private Map<Integer, Integer> quantities = new HashMap<>();

    @Override
    public void addProduct(Product product, int quantity) {
        products.put(product.getProductId(), product);
        quantities.put(product.getProductId(),quantities.getOrDefault(product.getProductId(), 0) + quantity);
        System.out.println("Inventory Updated.");
    }

    @Override
    public Product getProductById(int productId) {
        return products.get(productId);
    }

    @Override
    public int getQuantity(int productId) {
        return quantities.getOrDefault(productId, 0);
    }

    @Override
    public void reduceQuantity(int productId, int qty) {
        int current = quantities.getOrDefault(productId, 0);
        quantities.put(productId, current - qty);
    }
}