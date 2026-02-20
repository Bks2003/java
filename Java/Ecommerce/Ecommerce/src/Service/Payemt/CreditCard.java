package Service.Payemt;

import Service.Discount.PaymentInterface;

public class CreditCard implements PaymentInterface {

    @Override
    public void pay() {
        System.out.println("Pay via credit card...!!!");
    }
}
