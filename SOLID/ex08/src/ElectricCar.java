public class ElectricCar implements Engine, Rechargeable {
    @Override
    public void startEngine() {
        System.out.println("Electric motor started!");
    }
    
    @Override
    public void recharge(int kWh) {
        System.out.println("Recharged with " + kWh + " kWh");
    }
}