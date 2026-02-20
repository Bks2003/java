import java.util.ArrayList;
import java.util.List;
public class SaleService {
    private final InventoryService inventoryService;
    public SaleService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    public void processSale(String saleInput) {
        List<SaleItem> saleItems = new ArrayList<>();
        double total = 0.0;

        String[] items = saleInput.split(";");
        for (String item : items) {
            String[] details = item.split("\\|");
            int productId = Integer.parseInt(details[0]);
            int qty = Integer.parseInt(details[1]);
            Product product = inventoryService.getProductById(productId);
            int available = inventoryService.getQuantity(productId);

            if (product != null && available >= qty) {
                inventoryService.reduceQuantity(productId, qty);
                SaleItem saleItem = new SaleItem(product, qty);
                saleItems.add(saleItem);
                total += saleItem.getTotalPrice();
            }
        }
        printBill(saleItems, total);
    }
    private void printBill(List<SaleItem> saleItems, double total) {
        System.out.println("== Bill ==");
        for (SaleItem item : saleItems) {
            System.out.println(item.toBillString());
        }
        System.out.println("== Total ==");
        System.out.println(total);
        System.out.println("========");
    }
}