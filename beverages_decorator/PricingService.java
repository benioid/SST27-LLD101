package beverages_decorator;

public class PricingService {
    public double getPrice(String itemName, String size) {
        switch (itemName.toLowerCase()) {
            case "cappuccino":
                return size.equals("large") ? 12.50 : 10.00;
            case "latte":
                return size.equals("large") ? 22.50 : 20.00;
            case "espresso":
                return size.equals("large") ? 7.50 : 5.00;
            default:
                return 8.00;
        }
    }
    
    public boolean isAvailable(String itemName) {
        return itemName.toLowerCase().equals("cappuccino") || 
               itemName.toLowerCase().equals("latte") || 
               itemName.toLowerCase().equals("espresso");
    }
}