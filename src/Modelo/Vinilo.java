package Modelo;

public class Vinilo {
    private String album;
    private String artista;
    private String year;

    public Vinilo(String alb,String art,String y){
        this.album= alb;
        this.artista= art;
        this.year=y;
    }

    public String getAlbum() {return album;}
    public String getArtista() {return artista;}
    public String getYear() {return year;}

    @Override
    public String toString() {
        return this.album + " - " + artista + " - " + year;
    }
}
