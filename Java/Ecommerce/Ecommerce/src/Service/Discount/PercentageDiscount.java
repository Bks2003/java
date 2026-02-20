package Service.Discount;

public class PercentageDiscount implements DiscountInterface {
    final double percentage;
    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double calculate(double total) {
        double amount=percentage*(total)/100;
        System.out.println("Applied "+percentage+"% on cart");
        return amount;
    }
}
