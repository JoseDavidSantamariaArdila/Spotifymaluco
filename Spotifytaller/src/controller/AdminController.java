package controller;

import model.*;
import service.ArtistService;
import service.CustomerService;
import service.PlaylistService;
import service.SongsService;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AdminController implements Serializable{
    private PlaylistService playlistService;
    private ArtistService artistService;
    private CustomerService customerService;
    private SongsService songsService;

    public AdminController(PlaylistService playlistService,
                           ArtistService artistService,
                           CustomerService customerService,
                           SongsService songsService) {
        this.playlistService = playlistService;
        this.artistService = artistService;
        this.customerService = customerService;
        this.songsService = songsService;
    }
    public AdminController(){
        this.playlistService = new PlaylistService();
        this.artistService = new ArtistService();
        this.customerService = new CustomerService();
        this.songsService = new SongsService();

    }

    public PlaylistService getPlaylistService() {
        return playlistService;
    }

    public ArtistService getArtistService() {
        return artistService;
    }

    public CustomerService getCustomerService() {
        return customerService;
    }

    public SongsService getSongsService() {
        return songsService;
    }
    public void addArtist(String name){

        if (name == null || name.isBlank()) {

        }

        artistService.addArtist(name);
    }
    public void addCustomer(String nombre,String apellido,String usuario,String contrasena,int edad ){
        customerService.addToList(nombre,apellido,usuario,contrasena,edad);}
    public void addToList(String nombre){
        playlistService.addToList(nombre);}
    public void addCancion(String songName, String songGenre, int songDuration, String songAlbum) {
        songsService.addSong(songName,songGenre,songDuration,songAlbum);
    }

    public void deleteArtistById( UUID idBuscado){


        boolean artistWasRemoved = artistService.deleteArtist(idBuscado);

        if (artistWasRemoved) {
            songsService.deleteSongsFromArtist(idBuscado);
            playlistService.deleteSongsFromArtist(idBuscado);
            customerService.deleteArtistFromFollowersOfAllCustomers(idBuscado);
        }
    }

    public void removeSongById (UUID songId) {
        playlistService.deleteSongFromPlaylistById(songId);
        artistService.removeSongById(songId);
        songsService.removeFromListById(songId);


    }

        /*
        boolean seEliminoAlgo = false;
        for(Playlist playlistActual: playlistService.getPlaylists()){
            for(Song cancionActual:playlistActual.getCancionesDeLaPlaylist())  {
                if(songId.equals(cancionActual.getId())){
                    playlistActual.removeFromPlaylist(cancionActual);
                    seEliminoAlgo = true;
                    break;
                    //ESTO LO HACE PLAYLISTLIST
                }
            }
        }


        if(!seEliminoAlgo){
            System.out.println("no se encontro la cancion en ninguna playlist");
        }
        seEliminoAlgo=false;
        for(Song cancionAChequear: songsService.getCancionesCreadas()){
            if(cancionAChequear.getId().equals(songId)){
                songsService.getCancionesCreadas().remove(cancionAChequear);
                seEliminoAlgo=true;

                //ESTO LO HACE SONGSLIST
            }
        }
        if(!seEliminoAlgo){
            System.out.println("no se encontro ninguna cancion con ese ID");
        }
    }*/
    public void deletePlaylistTroughId(UUID playlistId){
        playlistService.removePlaylistFromId(playlistId);
    }
    public void deleteCustomerTroughId(UUID ClienteId){
        customerService.removeCustomerFromId(ClienteId);
    }



    public void setPlaylistService(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    public void setArtistService(ArtistService artistService) {
        this.artistService = artistService;
    }

    public void setCustomerService(CustomerService customerService) {
        this.customerService = customerService;
    }

    public void setSongsService(SongsService songsService) {
        this.songsService = songsService;
    }
    public void writePopularityReport() throws IOException {
      try{File file = new File("reportePopularidad.txt");
      FileOutputStream outputStream = new FileOutputStream(file);
      HashMap<String,Integer> popularidades=artistService.getPopularitiesInOrder();
      for(Map.Entry<String,Integer> entry :popularidades.entrySet()){
          byte[] strToBytes = entry.getKey().getBytes();
          if(entry.getValue()>0){

      outputStream.write(strToBytes);
      outputStream.write(entry.getValue());}



        }
        outputStream.close();

    }catch(IOException problema){
          System.out.println("Hubo un error al intentar abrir el Archivo");

      }}
    public void writeReporteClientes() throws IOException{
        try{File file =new File("reporteClientes.txt");
        FileOutputStream outputStream = new FileOutputStream(file);

        for(Customer c:customerService.getListaDeClientes()){
            Customerstats estadisticas = new Customerstats(c);
            byte[] strToBytes = c.getName().getBytes();
            outputStream.write(strToBytes);
            strToBytes=estadisticas.toString().getBytes();
            outputStream.write(strToBytes);


        }
        outputStream.close();
    }catch(IOException problema){
            System.out.println("Hubo un error al intentar abrir el Archivo");

        }}
    public void SaveServices() throws IOException{
       try{ File miArchivoArtistas = new File("Artistas.dat");


            FileOutputStream fileOutASrvc = new FileOutputStream("Artistas.dat");
            ObjectOutputStream outASrvc= new ObjectOutputStream(fileOutASrvc);
            outASrvc.writeObject(artistService);

            fileOutASrvc.close();
            outASrvc.close();



    File miArchivoCanciones = new File("Canciones.dat");


    FileOutputStream fileOutSongSrvc = new FileOutputStream("Canciones.dat");
    ObjectOutputStream outSongSrvc= new ObjectOutputStream(fileOutSongSrvc);
            outSongSrvc.writeObject(artistService);

            fileOutSongSrvc.close();
            outSongSrvc.close();

        File miArchivoPlaylists = new File("Playlist.dat");


        FileOutputStream fileOutPlaylistSrvc = new FileOutputStream("Canciones.dat");
        ObjectOutputStream outPlaylistSrvc= new ObjectOutputStream(fileOutSongSrvc);
        outSongSrvc.writeObject(playlistService);

        fileOutPlaylistSrvc.close();
        outPlaylistSrvc.close();

        File miArchivoClientes = new File("Clientes.dat");


        FileOutputStream fileOutClientSrvc = new FileOutputStream("Canciones.dat");
        ObjectOutputStream outClientSrvc= new ObjectOutputStream(fileOutClientSrvc);
        outSongSrvc.writeObject(customerService);

        fileOutClientSrvc.close();
        outClientSrvc.close();}
       catch(IOException problema){
           System.out.println("Hubo un error al intentar abrir uno de los archivos");

       }


}

        }







