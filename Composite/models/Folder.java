package models;

import java.util.ArrayList;
import java.util.List;


public class Folder implements FileSystemItem {
    List<FileSystemItem> fileSystemItems = new ArrayList<>();

    public boolean addFileSystemItem(FileSystemItem f){
        fileSystemItems.add(f);
        return true;
    }

    @Override
    public int getSize(){
        int size = 0;
        for(FileSystemItem item : fileSystemItems){
            size += item.getSize();
        }
        return size;
    }
}