public class CommandProcessor {
    private final InventoryService inventoryService;
    private final SaleService saleService;
    private final StockService stockService;

    public CommandProcessor(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
        this.saleService = new SaleService(inventoryService);
        this.stockService = new StockService(inventoryService);
    }

    public void process(String command) {
        if (command.startsWith("INVENTORY=>")) {
            String[] data = command.split("=>")[1].split("\\|");
            int id = Integer.parseInt(data[0]);
            String name = data[1];
            int qty = Integer.parseInt(data[2]);
            double price = Double.parseDouble(data[3]);
            inventoryService.addProduct(new Product(id, name, price), qty);
        } 
        else if (command.startsWith("SALE=>")) {
            saleService.processSale(command.split("=>")[1]);
        } 
        else if (command.startsWith("STOCK=>")) {
            int id = Integer.parseInt(command.split("=>")[1]);
            stockService.checkStock(id);
        }
    }
}