package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Artist {
    private UUID id;
    private String name;
    List<Song> cancionesDelArtista= new ArrayList<Song>();
    private int popularidad ;

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Song> getCancionesDelArtista() {
        return cancionesDelArtista;
    }
    public int getPopularidad(){ return popularidad;}

    public Artist(UUID id, String name) {
        this.id = id;
        this.name = name;
    }
    public Artist(String name ) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public Artist() {
        this.id = UUID.randomUUID();
        this.name = "UNKNOWN";
    }

    public void setName(String name) {
        this.name = name;
    }

    public void removeSong(Song cancion){
        cancionesDelArtista.remove(cancion);
    }
    public void add2ToPopularity(){
        popularidad=popularidad+2;
    }
    public void take2fromPopularity(){
        popularidad=popularidad-2;
    }
    public void add1ToPopularity(){
        popularidad=popularidad+1;
    }
    public void take1fromPopularity(){
        popularidad=popularidad-1;
    }



    @Override
    public String toString() {
        return "Id: " +
                id +" - "
                + "Nombre:" + name + '\''
                ;
    }

}

