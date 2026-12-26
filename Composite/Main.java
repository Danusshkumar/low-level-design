import models.*;

public class Main {
    public static void main(String[] args){
        File f1 = new File(5);
        File f2 = new File(8);
        File f3 = new File(10);
        Folder folder1 = new Folder();
        folder1.addFileSystemItem(f1);
        Folder folder2 = new Folder();
        folder2.addFileSystemItem(f2);
        folder1.addFileSystemItem(folder2);
        Folder folder3 = new Folder();
        folder3.addFileSystemItem(f3);
        folder2.addFileSystemItem(folder3);
        System.out.println(folder1.getSize());
    }
}