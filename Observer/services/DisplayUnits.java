package services;

public class DisplayUnits implements Observer{

    private String name;

    public DisplayUnits(String name){
        this.name = name;
    }

    @Override
    public void update(int temp){
        System.out.println("Temperature Updated as " + temp + " - from Display Units " + name);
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