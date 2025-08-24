public class Demo10 {
    public static void main(String[] args) {
        Logger consoleLogger = new ConsoleLogger();
        ReportService reportService = new ReportService(consoleLogger);
        reportService.generate();
        
        Logger fileLogger = new FileLogger();
        ReportService fileReportService = new ReportService(fileLogger);
        fileReportService.generate();
    }
}
