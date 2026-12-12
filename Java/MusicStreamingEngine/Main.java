public class Main{
    public static void main(String[] args) {
        
        int[] trackNumbers = {1, 2, 3, 4, 5};
        String[] songTitles = {"Song 1", "Song 2", "Song 3", "Song 4", "Song 5"};
        int[] songDurations = {120, 150, 180, 210, 240};
        Artist[] artists = {
            new Artist("Artist 1", "A1", true),
            new Artist("Artist 2", "A2", false),
            new Artist("Artist 1", "A1", true),
            new Artist("Artist 2", "A2", false),
            new Artist("Artist 3", "A3", true)
        };

        Album album1 = new Album("Album 1", 2020, trackNumbers, songTitles, songDurations, artists);
        Playlist playlist1 = new Playlist("Playlist 1");
        playlist1.addSong(album1, "Song 1", artists[0]);
        playlist1.addSong(album1, "Song 2", artists[1]);
        playlist1.addSong(album1, "Song 3", artists[2]);
        playlist1.displayPlaylist();    
        playlist1.totalDuration();
    }
}
