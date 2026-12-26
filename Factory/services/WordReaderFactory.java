package services;

public class WordReaderFactory implements ReaderFactory {
    @Override
    public Reader getReader(){
        return new WordReader();
    }
}