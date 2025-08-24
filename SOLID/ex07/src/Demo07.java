public class Demo07 {
    public static void main(String[] args) {
        Printer printer = new BasicPrinter();
        printer.print("Hello");
        
        AllInOneMachine allInOne = new AllInOneMachine();
        allInOne.print("Document");
        allInOne.scan("/tmp/out");
        allInOne.fax("555-1234");
    }
}
