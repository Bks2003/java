package Service.Cart;

import Model.Cart;

public interface CartServiceInterface {
    void addToCart(Cart cart);
    double getTotalAmount();
    void applyDiscount(double discount);

}
