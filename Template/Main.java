import services.*;

public class Main {
    public static void main(String[] args){
        Parser p = new CSVParser();
        p.openFile();
        p.parseFile();
        p.closeFile();
        p = new XMLParser();
        p.openFile();
        p.parseFile();
        p.closeFile();
    }
}