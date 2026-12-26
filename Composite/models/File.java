package models;

public class File implements FileSystemItem {
    int size;

    public File(int size){
        this.size = size;
    }

    @Override
    public int getSize(){
        return size;
    }
}