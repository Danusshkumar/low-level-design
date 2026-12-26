import services.*;

public class Main {
    public static void main(String[] args){
        Observer m1 = new MobilePhones("M - 1");
        Observer d1 = new DisplayUnits("D - 1");
        m1.subscribe();
        d1.subscribe();
        WeatherMonitoringSystem.updateTemperature(30);

        Observer m2 = new MobilePhones("M - 2");
        Observer d2 = new DisplayUnits("D - 2");
        m2.subscribe();
        d2.subscribe();
        WeatherMonitoringSystem.updateTemperature(35);

        m1.unsubscribe();
        d1.unsubscribe();
        WeatherMonitoringSystem.updateTemperature(25);
    }
}