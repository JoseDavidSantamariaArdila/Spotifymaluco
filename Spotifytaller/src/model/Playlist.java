package model;

import service.SongsService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Playlist {
    private UUID id;
    private String name;
    private List<Song> cancionesDeLaPlaylist ;

    public Playlist( String name) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.cancionesDeLaPlaylist = new ArrayList<Song>();

    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Playlist :" +
                id +
                " - nombre " + name + '\'' ;
    }

    public List<Song> getCancionesDeLaPlaylist() {
        return cancionesDeLaPlaylist;
    }


    public void setCancionesDeLaPlaylist(List<Song> cancionesDeLaPlaylist) {
        this.cancionesDeLaPlaylist = cancionesDeLaPlaylist;
    }

    public void removeFromPlaylist(Song cancionARemover){
        cancionesDeLaPlaylist.remove(cancionARemover);
    }
    public void removeFromPlaylist(String cancionARemover){
        for(Song s:cancionesDeLaPlaylist){
            if(s.getName().equals(cancionARemover)){
                for(Artist a: s.getListaDeAutores()){
                    a.take2fromPopularity();
                }
                cancionesDeLaPlaylist.remove(s);

                break;
            }
        }
    }

    public boolean removeFromPlaylist(UUID songId){

        Song songToRemove = getSongById(songId);

        if (songToRemove == null) {
            return false;
        }

        return cancionesDeLaPlaylist.remove(songToRemove);
    }


    public Song getSongById(UUID songId) {

        for (Song s : cancionesDeLaPlaylist) {
            if (s.getId().equals(songId)) {
                return s;
            }
        }
        return null;
    }
    public void addCancion(String cancion, SongsService canciones){
        for(Song c: canciones.getCancionesCreadas()){
            if(c.getName().equals(cancion)){
                cancionesDeLaPlaylist.add(c);
                for(Artist a:c.getListaDeAutores()){
                    a.add2ToPopularity();
                }
            }
        }



    }


}