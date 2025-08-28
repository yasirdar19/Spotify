import java.util.ArrayList;
import java.util.List;

public class Playlist {
    protected String name;
    protected List<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }

    public void playAllSongs() {
        System.out.println("Playing playlist: " + name);
        for (Song song : songs) {
            song.play();
        }
    }

    public String getName() {
        return name;
    }
}
