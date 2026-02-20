package Service.Product;

import Model.Product;

public interface ProductServiceInterface {
    void addProduct(Product p);
    Product getProduct(int id);
    boolean reduceQuantity(int id,int quantity);
}
