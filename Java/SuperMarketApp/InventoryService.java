public interface InventoryService {
    void addProduct(Product product, int quantity);
    Product getProductById(int productId);
    int getQuantity(int productId);
    void reduceQuantity(int productId, int qty);
}