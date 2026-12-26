package services;

public class MP4Player implements MediaPlayer {

    AdvancedMP4Player mediaPlayer = new AdvancedMP4Player();

    @Override
    public void playMedia(){
        mediaPlayer.playVideo();
    }
}