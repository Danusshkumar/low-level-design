package services;
import models.Video;

public class VideoConverter {
    public Video convertVideo(Video video){
        FileReader fr = new FileReader();
        String content = fr.readFile(video);
        VideoDecoder vd = new VideoDecoder();
        content = vd.decodeFile(content);
        VideoCompressor vc = new VideoCompressor();
        content = vc.compressFile(content);
        return new Video(content);
    }
}