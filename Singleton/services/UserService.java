package services;

public class UserService {
    public boolean login(String userName, String password) {
        System.out.println("Login successful");
        LoggerService logger = LoggerService.getLogger();
        logger.log("Logged in");
        return true;
    }
}