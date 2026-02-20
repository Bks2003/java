package Controller;
import Model.Cart;
import Model.Product;
import Service.Cart.CartServiceInterface;
import Service.Cart.CartService;
import Service.Discount.DiscountInterface;
import Service.Discount.PaymentInterface;
import Service.Product.ProductServiceInterface;
import Service.Discount.DiscountService;
import Service.Discount.FlatDiscount;
import Service.Discount.PercentageDiscount;
import Service.Payemt.CreditCard;
import Service.Payemt.DebitCard;
import Service.Payemt.PaymentService;
public class InputController {
    private final ProductServiceInterface productService;
    private final CartServiceInterface cartService;
    private final DiscountService discountService;
    private final PaymentService paymentService;
    public InputController(ProductServiceInterface productService) {
        this.productService = productService;
        this.cartService=new CartService(productService);
        this.discountService = new DiscountService(cartService);
        this.paymentService=new PaymentService(cartService);
    }
    public void process(String input) {
        if(input.startsWith("addProduct"))
        {
            String []command=input.split("\\|");
            int id=Integer.parseInt(command[1]);
            String name=command[2];
            String type=command[3];
            double price=Double.parseDouble(command[4]);
            int quantity=Integer.parseInt(command[5]);
            productService.addProduct(new Product(id,name,type,price,quantity));
        }
        else if(input.startsWith("cartProduct"))
        {
            String []command=input.split("\\|");
            int id=Integer.parseInt(command[1]);
            int quantity=Integer.parseInt(command[2]);
            cartService.addToCart(new Cart(id,quantity));
        }
        else if(input.startsWith("applyDiscount"))
        {
            String []command=input.split("\\|");
            String type=command[1];
            int value=Integer.parseInt(command[2]);
            DiscountInterface discount;
            if(type.equalsIgnoreCase("percentage"))
            {
                discount=new PercentageDiscount(value);
            }
            else{
                discount =new FlatDiscount(value);
            }
            discountService.applyDiscount(discount);
        }
        else if(input.startsWith("checkout"))
        {
            String []command=input.split("\\|");
            String payment=command[2]; // paypall
            PaymentInterface paymentInterface = null;
            if(payment.equals("Debit"))
            {
                paymentInterface=new DebitCard();
            }else if(payment.equals("Credit"))
            {
                paymentInterface=new CreditCard();
            }
            paymentService.processPayment(paymentInterface);
        }
    }
}
