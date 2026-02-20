package Service.Discount;

public class FlatDiscount implements DiscountInterface {

    final double amount;

    public FlatDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculate(double total) {
        System.out.println("Flat "+total+" applied to the product");
        return amount;
    }
}
