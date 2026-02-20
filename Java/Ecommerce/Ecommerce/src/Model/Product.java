package Model;

public classProduct {
    private final int id;
    private final String productName;
    private final String productType;
    private double price;
    private int stock;
    public Product(int id, String productName, String productType, double price, int stock) {
        this.id = id;
        this.productName = productName;
        this.productType = productType;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductType() {
        return productType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
}
