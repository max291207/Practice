public class Song {
    private int trackNumber;
    private String title;
    private int duration;

    //Aggregation
    private Artist artist;

    Song(int trackNumber, String title, int duration, Artist artist){
        this.trackNumber = trackNumber;
        this.title = title;
        setDuration(duration);
        this.artist = artist;
    }

    //getters
    public int getTrackNumber() {
        return trackNumber;
    }
    public String getTitle() {
        return title;
    }
    public int getDuration() {
        return duration;
    }
    public Artist getArtist() {
        return artist;
    }

    //setters
    public void setDuration(int duration) {
        if (duration>=15 && duration<=1800){
            this.duration = duration;
        }
        else{
            System.out.println("Duration must be between 15 and 1800 seconds. defaulting to 15 seconds.");
            this.duration = 15;
        }
    }
}
