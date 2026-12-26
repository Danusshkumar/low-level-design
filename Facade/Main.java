import models.*;
import services.*;

public class Main {
    public static void main(String[] args){
        Video video = new Video("Original Content");
        VideoConverter videoConverter = new VideoConverter();
        video = videoConverter.convertVideo(video);
        System.out.println(video);
    }
}