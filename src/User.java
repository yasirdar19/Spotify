import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private List<Playlist> playlists;

    public User(String username) {
        this.username = username;
        this.playlists = new ArrayList<>();
    }

    public Playlist createPlaylist(String name, String type) {
        Playlist playlist;
        switch (type.toLowerCase()) {
            case "pop":
                playlist = new PopPlaylist(name);
                break;
            case "rock":
                playlist = new RockPlaylist(name);
                break;
            case "jazz":
                playlist = new JazzPlaylist(name);
                break;
            default:
                playlist = new Playlist(name); // fallback
        }
        playlists.add(playlist);
        return playlist;
    }

    public void deletePlaylist(Playlist playlist) {
        playlists.remove(playlist);
    }

    public void addSongToPlaylist(Playlist playlist, Song song) {
        playlist.addSong(song);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlist.removeSong(song);
    }

    public void showPlaylists() {
        System.out.println(username + "'s Playlists:");
        for (Playlist p : playlists) {
            System.out.println(" - " + p.getName());
        }
    }
}
