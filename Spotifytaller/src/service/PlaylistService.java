package service;

import model.Artist;
import model.Playlist;
import model.Song;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlaylistService implements Serializable {
    private List<Playlist> playlists;

    public PlaylistService() {
        this.playlists = new ArrayList<Playlist>();
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }


    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }
    public void addToList(String name){
        Playlist nuevaPlaylist = new Playlist(name);
        playlists.add(nuevaPlaylist);}

    public void deleteSongFromPlaylistById(UUID idDeLaCancion){
        boolean seEliminoAlgo = false;
        for(Playlist playlistActual:playlists){
            for(Song cancion: playlistActual.getCancionesDeLaPlaylist()){
                if(cancion.getId().equals(idDeLaCancion)){
                    for(Artist a: cancion.getListaDeAutores()){
                        a.take2fromPopularity();
                    }
                    playlistActual.getCancionesDeLaPlaylist().remove(cancion);

                    seEliminoAlgo=true;
                    break;
                }
            }
        }
        if(!seEliminoAlgo){
            System.out.println("No hay una canción con este id en ninguna playlist");
        }
    }
    public void removePlaylistFromId(UUID playlistId){
        boolean seEliminoAlgo =false;
        for(Playlist playlistAChequear : playlists){
            if(playlistAChequear.getId().equals(playlistId)){
                for(Song s: playlistAChequear.getCancionesDeLaPlaylist()){
                    for(Artist a:s.getListaDeAutores()){
                        a.take2fromPopularity();
                    }
                }
                playlists.remove(playlistAChequear);
                seEliminoAlgo=true;
            }
        }
        if(!seEliminoAlgo){
            System.out.println(" no se encontro ninguna playlist con ese id");
        }
    }
    @Override
    public String toString() {
        return "Lista de Playlists:" +
                playlists
                ;
    }

    public void deleteSongsFromArtist(UUID idBuscado) {
    }
}