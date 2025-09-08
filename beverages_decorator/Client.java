package beverages_decorator;

public class Client {

	public static void main(String[] args) {
		

		
		Beverage coffee = new Cappuccino();
        System.out.println("Direct Cappuccino: " + coffee.cost());
		
		Beverage latte = new Latte();
        System.out.println("Direct Latte: " + latte.cost());
        
        Beverage espresso = new Espresso();
        System.out.println("Direct Espresso: " + espresso.cost());
		
		PricingService pricingService = new PricingService();
        
        Beverage adaptedCappuccino = new BeverageAdapter(pricingService, "cappuccino", "regular");
        System.out.println("Adapted Cappuccino (regular): " + adaptedCappuccino.cost());
        
        Beverage adaptedLatte = new BeverageAdapter(pricingService, "latte", "large");
        System.out.println("Adapted Latte (large): " + adaptedLatte.cost());
        
        Beverage adaptedEspresso = new BeverageAdapter(pricingService, "espresso", "regular");
        System.out.println("Adapted Espresso (regular): " + adaptedEspresso.cost());
		
		

	}

}