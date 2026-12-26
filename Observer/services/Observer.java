package services;

public interface Observer {
    public void update(int temperature);
    public boolean subscribe();
    public boolean unsubscribe();
}