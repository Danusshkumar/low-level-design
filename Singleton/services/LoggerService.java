package services;

public class LoggerService {
    // restricts from initialization
    private LoggerService(){}

    // restricted from accessing (also made static to access it easier)
    private static class InnerLoggerService {
        // restricted from accessing
        private static LoggerService logger = new LoggerService();
    }
    public static LoggerService getLogger(){
        return InnerLoggerService.logger;
    }

    public void log(String message){
        System.out.println("message" + "| logged");
    }
}