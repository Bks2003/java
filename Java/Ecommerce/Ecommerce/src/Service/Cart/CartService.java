package Service.Cart;

import Model.Cart;
import Service.Product.ProductServiceInterface;
import java.util.ArrayList;
import java.util.List;
public class CartService implements CartServiceInterface {
    private double totalAmount=0;
    private final ProductServiceInterface serviceInterface;
    private List<Cart> cartMap=new ArrayList<>();
    public CartService(ProductServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }
    @Override
    public void addToCart(Cart cart) {
        if(serviceInterface.reduceQuantity(cart.getProductId(),cart.getQuantity())){
            cartMap.add(cart);
            totalAmount+=cart.getQuantity()*serviceInterface.getProduct(cart.getProductId()).getPrice();
            System.out.println("->Added cart "+cart.getQuantity()+"X "+serviceInterface.getProduct(cart.getProductId()).getProductName()+" to cart");
        }
        else System.out.println("Products not added to cart");
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void applyDiscount(double discount){
        totalAmount-=discount;
    }
}
