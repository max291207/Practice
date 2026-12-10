    public class Playlist {
    
    private String title;
    private Song[] songs;
    private int numOfSongs = 0;

    Playlist(String title){
        this.title = title;
        this.songs = new Song[0];
    }

    public Song[] getSongs() {
        return songs;
    }
    public String getTitle() {
        return title;
    }
    public void setName(String title) {
        this.title = title;
    }

    public void addSong(Album album, String title, Artist artist){
        this.numOfSongs++;
        Song prevSongs[] = this.songs;
        this.songs = new Song[this.numOfSongs];
        for (int i=0; i<prevSongs.length; i++){
            this.songs[i] = prevSongs[i];
        }
        this.songs[this.numOfSongs - 1] = album.getSong(title, artist);
    }
    public void displayPlaylist(){
        for (Song song : songs){
            if(song != null && song.getArtist() != null){
                System.out.println(song.getTitle() + " by " + song.getArtist().getName() + " - " + song.getDuration() + "s");
            }
        }
    }

    public void totalDuration(){
        int totalDuration = 0;
        for (Song song : songs){
            if(song != null){
                totalDuration += song.getDuration();
            }
        }
        System.out.println("Total Duration: " + totalDuration + "s");
    }
}
