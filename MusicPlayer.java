public class MusicPlayer {

    private int volume = 50;
    private Song currentSong;

    public void play(Song song) {
        currentSong = song;
        System.out.println("Now Playing: " + song);
    }

    public void pause() {
        if (currentSong != null)
            System.out.println("Music Paused.");
        else
            System.out.println("No song playing.");
    }

    public void stop() {
        if (currentSong != null) {
            System.out.println("Music Stopped.");
            currentSong = null;
        } else {
            System.out.println("No song playing.");
        }
    }

    public void increaseVolume() {
        if (volume < 100) volume += 10;
        System.out.println("Volume: " + volume + "%");
    }

    public void decreaseVolume() {
        if (volume > 0) volume -= 10;
        System.out.println("Volume: " + volume + "%");
    }
}
