package controller;

import model.*;
import service.ArtistService;
import service.CustomerService;
import service.SongsService;

import java.io.*;

public class ClientController {

    private Customer cliente;

    public ClientController(Customer elcliente) {
        this.cliente = elcliente;
    }


    public ClientController(String contrasena,String Usuario, CustomerService clientesDelPrograma) {
        Customer micliente = null;
        for (Customer cliente : clientesDelPrograma.getListaDeClientes()) {
            if(cliente.getUsername().equals(Usuario)){
            if (cliente.getPassword().equals(contrasena)) {
                micliente = cliente;
                break;
            }}
        }
        this.cliente = micliente;
        //Anadir luego errores de contrasena
    }

    public Customer getCliente() {
        return cliente;
    }
    public String getPlaylistsInText(){
        return "" + cliente.getPlaylistsDelUsuario();
    }

    public void followArtist(ArtistService artistasDelPrograma, String nombreArtista){
        for(Artist artista:artistasDelPrograma.getListaDeArtistas()){
           if(artista.getName().equals(nombreArtista)){
               cliente.addToFollows(artista);
               artista.add1ToPopularity();
           }
        }
    }
    public void removePlaylist(String nombre){
        for(Playlist p:cliente.getPlaylistsDelUsuario()){
            if(p.getName().equals(nombre)){
                cliente.removeFromCustomerPlaylists(p);
                break;
            }
        }

    }

    public void unfollowArtist(ArtistService artistasDelPrograma, String nombreArtista) {

        for(Artist artista:artistasDelPrograma.getListaDeArtistas()){
            if(artista.getName().equals(nombreArtista)){
                cliente.removeFromFollows(artista);
                artista.take1fromPopularity();
            }
        }
    }
    public void addSongToPlaylist(String cancion, String playlist ,SongsService canciones){
        for(Playlist p: cliente.getPlaylistsDelUsuario()){
            if(p.getName().equals(playlist));
            p.addCancion(cancion,canciones);


        }

    }
    public String getPlaylistContent(String nombrePlaylist){
        for(Playlist p:cliente.getPlaylistsDelUsuario())
        {
            if(p.getName().equals(nombrePlaylist)){
                return ""+p.getCancionesDeLaPlaylist();
            }
        }
        return "";
    }
    public void removeSongFromPlaylist(String cancion, String playlist){
        for(Playlist p:cliente.getPlaylistsDelUsuario()){
            if(p.getName().equals(playlist)){
                p.removeFromPlaylist(cancion);

            }
            p.removeFromPlaylist(cancion);
        }

    }
    public void addPlaylist(String playlistNueva){
        Playlist extra = new Playlist(playlistNueva);

        cliente.getPlaylistsDelUsuario().add(extra);
    }

    public void getTop3() throws IOException{
       try{ File file = new File("Top 3 "+cliente.getName()+".txt");
        FileOutputStream outputStream = new FileOutputStream(file) ;


        Customerstats datos= new Customerstats(cliente);
        int itercion=1;
        for( String s:datos.getArtistasTop3()){

        outputStream.write(itercion);
        itercion++;
        outputStream.write(s.getBytes());}}
        catch(IOException problema){
           System.out.println("Hubo un error al intentar abrir el archivo");

    }
}}




