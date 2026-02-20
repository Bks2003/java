public class StockService {
    private final InventoryService inventoryService;

    public StockService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public void checkStock(int productId) {
        Product product = inventoryService.getProductById(productId);
        if (product != null) {
            System.out.println(product.getName() + " - " + inventoryService.getQuantity(productId));
        }
    }
}