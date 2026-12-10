public class Artist {
    
    private String name;
    private String artistID;
    private boolean verified;

    Artist(String name, String artistID, boolean verified){
        this.name = name;
        this.artistID = artistID;
        this.verified = verified;
    }

    //getters
    public String getArtistID() {
        return artistID;
    }
    public String getName() {
        return name;
    }
    public boolean getVerified(){
        return verified;
    }

    //setters
    public void setName(String name) {
        this.name = name;
    }
    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}
