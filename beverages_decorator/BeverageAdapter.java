package beverages_decorator;

public class BeverageAdapter extends Beverage {
    private PricingService pricingService;
    private String itemName;
    private String size;
    
    public BeverageAdapter(PricingService pricingService, String itemName, String size) {
        this.pricingService = pricingService;
        this.itemName = itemName;
        this.size = size;
    }
    
    @Override
    public int cost() {
        if (pricingService.isAvailable(itemName)) {
            return (int) pricingService.getPrice(itemName, size);
        }
        return 0;
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public String getSize() {
        return size;
    }
}