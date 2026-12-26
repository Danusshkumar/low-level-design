package services;

public abstract class Parser {

    public void openFile(){
        System.out.println("File Opened");
    }

    public void closeFile(){
        System.out.println("File closed");
    }

    public abstract void parseFile();
}