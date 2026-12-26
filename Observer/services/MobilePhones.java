package services;

public class MobilePhones implements Observer{

    private String name;

    public MobilePhones(String name){
        this.name = name;
    }

    @Override
    public void update(int temp){
        System.out.println("Temperature Updated as " + temp + " - from Mobile Phone " + name);
    }

    @Override
    public boolean subscribe(){
        WeatherMonitoringSystem.register(this);
        return true;
    }

    @Override
    public boolean unsubscribe(){
        WeatherMonitoringSystem.unregister(this);
        return true;
    }
}