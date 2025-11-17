package service;

import model.Artist;
import model.Song;

import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.*;

public class ArtistService implements Serializable {
    private List<Artist> listaDeArtistas;

    public ArtistService() {
        this.listaDeArtistas = new ArrayList<Artist>();
    }

    public List<Artist> getListaDeArtistas() {
        return listaDeArtistas;
    }

    public void setListaDeArtistas(List<Artist> listaDeArtistas) {
        this.listaDeArtistas = listaDeArtistas;
    }

    public void addToList(Artist nuevoArtista) {
        listaDeArtistas.add(nuevoArtista);
    }
    /*public void deleteArtistById( UUID idBuscado, ListOfPlaylists todasLasPlaylists, ListOfSongs todasLasCanciones){
        boolean Removido=false;
        for(Artist artista:listaDeArtistas ){
            if(artista.getId().equals(idBuscado)){
                //listaDeArtistas.remove(artista);
                for(Song cancionDelArtista:artista.getCancionesDelArtista()){
                    UUID idCancionActual=cancionDelArtista.getId();
                    todasLasPlaylists.deleteSongFromPlaylistById(idCancionActual,todasLasPlaylists);
                    todasLasCanciones.removeFromList(cancionDelArtista);

                }
                listaDeArtistas.remove(artista);
                Removido=true;
                break;
            }
        }
        if(!Removido){
            System.out.println("No se encontró a ningún artista con el id" + idBuscado);
        }
    }*/

    @Override
    public String toString() {
        return "Lista de Artistas:" +
                listaDeArtistas
                ;
    }

    public void addArtist(String name) {

        if (artistAlreadyExist(name)) {

        }

        Artist artist = new Artist(name);
        listaDeArtistas.add(artist);

    }

    public boolean artistAlreadyExist(String name) {

        for (Artist a : listaDeArtistas) {
            if (a.getName().equals(name)) {
                return true;
            }
        }

        return false;
    }


    public boolean deleteArtist(UUID idBuscado) {
        return false;
    }

    public void removeSongById(UUID songId) {
        for (Artist a : listaDeArtistas) {
            for (Song c : a.getCancionesDelArtista()) {
                if (c.getId().equals(songId)) {
                    a.removeSong(c);
                }
            }
        }
    }
    public HashMap getPopularitiesInOrder(){
        Map<String, Integer> popularidades=new HashMap<String,Integer>();
        for(Artist a:listaDeArtistas) {
            popularidades.put(a.getName(),a.getPopularidad());
        }
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(popularidades.entrySet());

        Collections.sort(entryList, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }
        });

        HashMap<String, Integer> popularidadesOrdenadas = new HashMap<>();
        for (Map.Entry<String, Integer> e : entryList) {
            popularidadesOrdenadas.put(e.getKey(), e.getValue());
        }
        return popularidadesOrdenadas;







    }
}


