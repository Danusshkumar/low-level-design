package services;

public class TextReaderFactory implements ReaderFactory {
    @Override
    public Reader getReader(){
        return new TextReader();
    }
}