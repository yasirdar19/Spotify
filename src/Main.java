public class Main {
    public static void main(String[] args) {
        User user = new User("Yasir");

        // Create playlists
        Playlist pop = user.createPlaylist("Punjabi Hits", "pop");
        Playlist rock = user.createPlaylist("New hits", "rock");
        Playlist jazz = user.createPlaylist("Urdu hits","jazz");

        // Add songs
        Song s1 = new Song("AT PEACE", "Karan Aujla", 2.4);
        Song s2 = new Song("HIGH ROLLERZ", "SMG", 3.1);
        Song s3 = new Song("PAL PAL", "AFUSIC", 3.2);

        user.addSongToPlaylist(pop, s1);
        user.addSongToPlaylist(rock, s2);
        user.addSongToPlaylist(rock, s3);

        // Show user playlists
        user.showPlaylists();

        // Play songs
        pop.playAllSongs();
        rock.playAllSongs();
        jazz.playAllSongs();
    }
}
