package services;
import models.Video;

public class FileReader {
    public String readFile(Video video){
        return video.getContent();
    }
}