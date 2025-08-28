public class Song {
    private String title;
    private String artist;
    private double duration; // in minutes

    public Song(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public double getDuration() {
        return duration;
    }

    public void play() {
        System.out.println("Playing: " + title + " by " + artist + " (" + duration + " mins)");
    }
}
