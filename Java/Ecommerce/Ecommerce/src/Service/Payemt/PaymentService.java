package Service.Payemt;
import Service.Cart.CartServiceInterface;
import Service.Discount.PaymentInterface;
public class PaymentService {
    private final CartServiceInterface cartServiceInterface;
    public PaymentService(CartServiceInterface cartServiceInterface) {
        this.cartServiceInterface = cartServiceInterface;
    }
    public void processPayment(PaymentInterface payment)
    {
        payment.pay();
    }
}
