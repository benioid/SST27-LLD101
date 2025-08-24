public class Demo03 {
    public static void main(String[] args) {
        ShippingStrategy expressShipping = new ExpressShipping();
        Shipment shipment = new Shipment(expressShipping, 2.0);
        ShippingCostCalculator calculator = new ShippingCostCalculator();
        System.out.println(calculator.cost(shipment));
    }
}
