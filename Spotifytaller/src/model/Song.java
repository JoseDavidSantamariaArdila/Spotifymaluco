package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Song {
    private UUID id;
    private String name;
    private String genre;
    private int durationInSeconds;
    private String album;
    private List<Artist> listaDeAutores= new ArrayList<Artist>();

    public Song(String name, String genre, int durationInSeconds, String album) {
        this.name = name;
        this.genre = genre;
        this.durationInSeconds = durationInSeconds;
        this.album = album;
        this.id=UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    public String getAlbum() {
        return album;
    }

    public List<Artist> getListaDeAutores() {
        return listaDeAutores;
    }

    public boolean hasArtist(UUID id) {
        for (Artist artist : listaDeAutores) {
            if (artist.getId().equals(id)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "Id: " +
                id +
                " - Nombre:" + name + '\'' +
                " - Nombre:" + name + '\'' +
                " - Genero: " + genre + '\'' +
                " - Duracion: " + durationInSeconds +'\'' +
                " - Album: " + album + '\'' ;
    }
}
