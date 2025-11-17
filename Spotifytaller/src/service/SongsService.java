package service;

import model.Artist;
import model.Song;

import java.io.*;
import java.util.*;

public class SongsService implements Serializable {
    private List<Song> cancionesCreadas;

    public SongsService() {
        this.cancionesCreadas = new ArrayList<Song>();

    }


    public List<Song> getCancionesCreadas() {
        return Collections.unmodifiableList(cancionesCreadas);
    }

    public void setCancionesCreadas(List<Song> cancionesCreadas) {
        this.cancionesCreadas = cancionesCreadas;
    }
    public void addToList(Song nuevaCancion){
        cancionesCreadas.add(nuevaCancion);}
    public void removeFromList(Song cancionARemover){

        cancionesCreadas.remove(cancionARemover);
    }

    @Override
    public String toString() {
        return "Lista de Canciones:" +
                cancionesCreadas
                ;
    }
    public void addSong(String name, String genero, int duracion,String album ){
        Song cancion = new Song(name,genero,duracion,album);
        cancionesCreadas.add(cancion);
    }

    public void deleteSongsFromArtist(UUID idBuscado) {

        List<Song> songsToRemove = new ArrayList<>();

        for (Song s : cancionesCreadas) {
            if (s.hasArtist(idBuscado)) {
                songsToRemove.add(s);
                /*for(Artist a : s.getListaDeAutores() ){

                }*/
            }
        }

        cancionesCreadas.removeAll(songsToRemove);
    }

    public void removeFromListById(UUID songId) {
        for(Song s:cancionesCreadas){
            if(s.getId().equals(songId)){
                cancionesCreadas.remove(s);
            }

        }
    }






    }

