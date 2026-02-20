public class SaleItem {
    private final Product product;
    private final int quantity;

    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public String toBillString() {
        return product.getProductId() + " - " + product.getName() + " - " + quantity
                + " - " + product.getPrice() + " - N/A - " + getTotalPrice();
    }
}