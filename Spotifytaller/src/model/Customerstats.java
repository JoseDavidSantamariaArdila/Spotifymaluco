package model;

import java.util.*;

public class Customerstats {
    private int CancionesEnListas = 0;
    private int ArtistasSeguidos;
    private String ArtistaMasEscuchado;
    private List<String> ArtistasTop3;

    public Customerstats(int cancionesEnListas, int artistasSeguidos, String artistaMasEscuchado) {
        CancionesEnListas = cancionesEnListas;
        ArtistasSeguidos = artistasSeguidos;
        ArtistaMasEscuchado = artistaMasEscuchado;
        ArtistasTop3=new ArrayList<String>();
    }
    public Customerstats(Customer cliente){
        HashMap<String,Integer> artistasYaPresentes=new HashMap<String, Integer>();
        for(Playlist p:cliente.getPlaylistsDelUsuario()){
            for(Song s:p.getCancionesDeLaPlaylist()){
                CancionesEnListas++;
                for(Artist a:s.getListaDeAutores()){
                    if(!artistasYaPresentes.containsKey(a.getName())){
                        artistasYaPresentes.put(a.getName(),1);
                    }
                    else{
                        int nuevoValor= artistasYaPresentes.get(a.getName())+1;
                        artistasYaPresentes.remove(a.getName());
                        artistasYaPresentes.put(a.getName(),nuevoValor);
                    }

                }

            }
        }
        int max1 = 0;
        String nombreArtistaMax1 = " ";
        int max2 = 0;
        String nombreArtistaMax2 = " ";
        int max3 = 0;
        String nombreArtistaMax3 = " ";


        for(Map.Entry<String,Integer> entrada :artistasYaPresentes.entrySet()){
            if( entrada.getValue()>max1){
                max3=max2;
                nombreArtistaMax3=nombreArtistaMax2;
                max2=max1;
                nombreArtistaMax2=nombreArtistaMax1;
                max1= entrada.getValue();
                nombreArtistaMax1=entrada.getKey();

            }
            else if(entrada.getValue()>max2){
                max3=max2;
                nombreArtistaMax3=nombreArtistaMax2;
                max2=entrada.getValue();
                nombreArtistaMax2=entrada.getKey();

            }
            else if(entrada.getValue()>max3){
                max3=entrada.getValue();
                nombreArtistaMax3= entrada.getKey();

            }
        }
        ArtistaMasEscuchado=nombreArtistaMax1;
        ArtistasTop3 = new ArrayList<String>();
        ArtistasTop3.add(nombreArtistaMax1);
        ArtistasTop3.add(nombreArtistaMax2);
        ArtistasTop3.add(nombreArtistaMax3);




        //Algoritmo de organización aquí
        ArtistasSeguidos=cliente.getArtistasSeguidos().size();


    }
    public List<String > getArtistasTop3(){
        return ArtistasTop3;
    }

    @Override
    public String toString() {
        return
                "Canciones en listas de reproducción:" + CancionesEnListas +
                " Artistas seguidos:" + ArtistasSeguidos +
                "Artista mas escuchado:" + ArtistaMasEscuchado + '\''
                ;
    }
}

