import java.lang.classfile.AttributeMapper.AttributeStability;

public class Album {
    private String title;
    private int releaseYear;
    private Song[] songs;
    private int[] trackNumbers;
    private String[] songTitles;
    private int[] songDurations;
    private Artist[] artists;

    Album(String title, int releaseYear, int[] trackNumbers, String[] songTitles,
          int[] songDurations, Artist[] artists){

        this.title = title;
        this.releaseYear = releaseYear;
        this.songs = new Song[trackNumbers.length];
        for (int i=0; i<trackNumbers.length; i++){

            this.songs[i] = new Song(trackNumbers[i], songTitles[i], songDurations[i], artists[i]);
        }
    }
    public String getTitle() {
        return title;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public Song[] getSongs() {
        return songs;
    }
    public Song getSong(String title, Artist artist){
        for(Song song : songs){
            if (title.equals(song.getTitle()) && artist.equals(song.getArtist())){
                return song;
            }
        }
        System.out.println("Song not Found.");
        return null;
        
    }
}
