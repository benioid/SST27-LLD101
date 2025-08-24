public class Demo09 {
    public static void main(String[] args) {
        OrderRepository sqlRepo = new SqlOrderRepository();
        OrderController controller = new OrderController(sqlRepo);
        controller.create("ORD-1");
        
        OrderRepository mongoRepo = new MongoOrderRepository();
        OrderController mongoController = new OrderController(mongoRepo);
        mongoController.create("ORD-2");
    }
}
