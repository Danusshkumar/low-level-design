import services.*;

public class Main {
    public static void main(String[] args){
        Reader reader;
        reader = new PDFReaderFactory().getReader();
        System.out.println(reader.readFile()); // passing pdf file
        reader = new TextReaderFactory().getReader();
        System.out.println(reader.readFile()); // text file
        reader = new WordReaderFactory().getReader();
        System.out.println(reader.readFile()); // word file
    }
}