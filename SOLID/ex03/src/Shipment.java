public class Shipment {
    private ShippingStrategy shippingStrategy;
    private double weightKg;
    
    public Shipment(ShippingStrategy shippingStrategy, double weightKg) {
        this.shippingStrategy = shippingStrategy;
        this.weightKg = weightKg;
    }
    
    public double calculateShippingCost() {
        return shippingStrategy.calculateCost(weightKg);
    }
}