
public class OrderCalculator {
    public double calculatorFinalPrice(Order order, DiscountStrategy strategy) {
        return strategy.applyDiscount(order);
    }
}
