package services;
import java.util.List;
import java.util.ArrayList;

public class WeatherMonitoringSystem {

    private static List<Observer> subscribers = new ArrayList<>();

    private static int temperature = 30;

    public static boolean register(Observer Observer){
        subscribers.add(Observer);
        return true;
    }

    public static boolean unregister(Observer Observer){
        subscribers.remove(Observer);
        return true;
    }

    public static void updateTemperature(int temp){
        temperature = temp;
        for(Observer subscriber : subscribers) {
            subscriber.update(temp);
        }
    }
}