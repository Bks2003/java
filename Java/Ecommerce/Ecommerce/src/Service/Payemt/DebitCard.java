package Service.Payemt;

import Service.Discount.PaymentInterface;

public class DebitCard implements PaymentInterface {

    @Override
    public void pay() {
        System.out.println("Pay via debit card..!!");
    }
}
