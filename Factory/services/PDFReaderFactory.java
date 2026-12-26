package services;

public class PDFReaderFactory implements ReaderFactory {
    @Override
    public Reader getReader(){
        return new PDFReader();
    }
}