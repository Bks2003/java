package Service.Discount;
import Service.Cart.CartServiceInterface;

public class DiscountService{
    private final CartServiceInterface cartService;
    public DiscountService(CartServiceInterface cartService) {
        this.cartService = cartService;
    }
    public void applyDiscount(DiscountInterface discountInterface)
    {
        double discount=discountInterface.calculate(cartService.getTotalAmount());
        cartService.applyDiscount(discount);
        System.out.println("New total after discount :"+cartService.getTotalAmount());
    }

}
