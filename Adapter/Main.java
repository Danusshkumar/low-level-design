import services.*;

public class Main {
    public static void main(String[] args){
        MediaPlayer player;
        player = new MP3Player();
        player.playMedia();
        player = new MP4Player();
        player.playMedia();
    }
}