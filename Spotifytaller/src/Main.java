import controller.AdminController;
import controller.ClientController;
import model.*;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.UUID;

public class Main {


    public static void main(String[] args) {
        int switchController=0;
        AdminController adminController = new AdminController();
        Scanner scanner = new Scanner(System.in);
        do{




            // This is the way to ask for the user input



            System.out.println("Bienvenido a tu programa de música. Ingresa:");
            System.out.println("1 Si vas a ingresar como Admin");
            System.out.println("2 si vas a ingresar como cliente");
            System.out.println("3 para salir del programa");
            try{
            switch(scanner.nextInt()) {
                case 1:
                    System.out.println("Bienvenido Admin. Ingresa:");
                    System.out.println(" 1 para ingresar a un artista nuevo al programa");
                    System.out.println(" 2 para ingresar a un cliente nuevo al programa");
                    System.out.println(" 3 para ingresar una playlist nueva al programa");
                    System.out.println(" 4 para ingresar una canción nueva al programa");
                    System.out.println(" 5 para eliminar a un artista del programa");
                    System.out.println("6 para eliminar a un cliente del programa");
                    System.out.println("7 para eliminar una playlist del programa");
                    System.out.println("8 para eliminar una canción del programa");
                    System.out.println("9 para salir del programa");

                    switchController = scanner.nextInt();
                    do {
                        try {

                            switch (switchController) {
                                case 1:
                                    scanner.nextLine();
                                    System.out.println("Ingresa el nombre del artista:");
                                    String artistName = scanner.nextLine();

                                    adminController.addArtist(artistName);
                                    //AQUI FALTA CHEQUEO ERROR ALREADY EXISTS

                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    break;
                                case 2:
                                    scanner.nextLine();
                                    System.out.println("Ingresa el nombre de usuario del Cliente:");
                                    String customerUsername = scanner.nextLine();
                                    System.out.println("Ingresa la contraseña del cliente:");
                                    String customerPassword = scanner.nextLine();
                                    System.out.println("Ingresa el nombre del Cliente:");
                                    String customerName = scanner.nextLine();
                                    System.out.println("Ingresa el apellido del Cliente:");
                                    String customerLastname = scanner.nextLine();
                                    System.out.println("Ingresa la edad del Cliente:");
                                    int customerAge = Integer.parseInt(scanner.nextLine());

                                    adminController.addCustomer(customerName, customerLastname, customerUsername, customerPassword, customerAge);
                                    //AQUI FALTA CHEQUEO ERROR ALREADY EXISTS
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    break;
                                case 3:
                                    scanner.nextLine();
                                    System.out.println("Ingresa el nombre de la playlist:");
                                    String playlistName = scanner.nextLine();

                                    adminController.addToList(playlistName);
                                    //AQUI FALTA CHEQUEO ERROR ALREADY EXISTS
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    break;
                                case 4:
                                    scanner.nextLine();
                                    System.out.println("Ingresa el nombre de la canción:");
                                    String songName = scanner.nextLine();
                                    System.out.println("Ingresa el género de la canción:");
                                    String songGenre = scanner.nextLine();
                                    System.out.println("Ingresa la duración de la canción en segundos:");
                                    int songDuration = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.println("Ingresa el álbum de la canción:");
                                    String songAlbum = scanner.nextLine();

                                    adminController.addCancion(songName, songGenre, songDuration, songAlbum);
                                    //AQUI FALTA CHEQUEO ERROR ALREADY EXISTS

                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    break;
                                case 5:
                                    scanner.nextLine();
                                    Scanner lectorDeId1 = new Scanner(System.in);
                                    System.out.println("Los artistas actuales son: ");
                                    System.out.println(adminController.getArtistService().toString());
                                    System.out.println("Ingrese a continuación el ID del Artista que desea borrar");
                                    UUID idArtistaAEliminar = UUID.fromString(lectorDeId1.nextLine());
                                    adminController.deleteArtistById(idArtistaAEliminar);
                                    //AQUI FALTA ERROR DOES NOT EXIST
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    lectorDeId1.close();
                                    break;
                                case 6:
                                    scanner.nextLine();
                                    Scanner lectorDeId2 = new Scanner(System.in);
                                    System.out.println("Los clientes actuales son: ");
                                    System.out.println(adminController.getCustomerService().toString());
                                    System.out.println("Ingrese a continuación el ID del Cliente que desea borrar");
                                    UUID idClienteAEliminar = UUID.fromString(lectorDeId2.nextLine());
                                    adminController.deleteCustomerTroughId(idClienteAEliminar);
                                    //AQUI FALTA ERROR DOES NOT EXIST
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    lectorDeId2.close();
                                    break;
                                case 7:
                                    scanner.nextLine();
                                    Scanner lectorDeId3 = new Scanner(System.in);
                                    System.out.println("Las playlists actuales son: ");
                                    System.out.println(adminController.getPlaylistService().toString());
                                    System.out.println("Ingrese a continuación el ID de la playlist que desea borrar");
                                    UUID idPlaylistAEliminar = UUID.fromString(lectorDeId3.nextLine());
                                    adminController.deletePlaylistTroughId(idPlaylistAEliminar);
                                    //AQUI FALTA ERROR DOES NOT EXIST
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    lectorDeId3.close();
                                    break;
                                case 8:
                                    scanner.nextLine();
                                    Scanner lectorDeId4 = new Scanner(System.in);
                                    System.out.println("Las canciones actuales son: ");
                                    System.out.println(adminController.getSongsService().toString());
                                    System.out.println("Ingrese a continuación el ID de la cancion que desea borrar");
                                    UUID idCancionAEliminar = UUID.fromString(lectorDeId4.nextLine());
                                    adminController.removeSongById(idCancionAEliminar);
                                    //AQUI FALTA ERROR DOES NOT EXIST
                                    System.out.println(" Ingresa un numero de 1 a 8 para seguir agregando datos");
                                    switchController = scanner.nextInt();
                                    lectorDeId4.close();
                                    break;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Ese no es un numero valido.");
                            switchController = 0;
                        }
                    } while (switchController > 8);
                case 2:
                    System.out.println("Bienvenido a Pootify. Ingrese");
                    System.out.println("1 para hacer login");
                    System.out.println("2 para crear su cuenta. ");
                    switchController = scanner.nextInt();
                    switch (switchController) {
                        case 1:
                            ClientController usuario = null;
                            boolean itworked = false;
                            while (!itworked) {
                                System.out.println("Ingrese su nombre de usuario");
                                scanner.nextLine();
                                String username = scanner.nextLine();
                                System.out.println("Ingrese su contrasena:");
                                String password = scanner.nextLine();

                                usuario = new ClientController(username, password, adminController.getCustomerService());
                                //Anadir error que garantize que se crea, por ahora uso un if
                                if (!usuario.equals(null)) {
                                    itworked = true;
                                }
                                if (!itworked) {
                                    System.out.println("Algo salio mal con su usuario o contrasena.");
                                }

                            }
                            System.out.println("Bienvenido" + usuario.getCliente().getUsername());
                            System.out.println("Ingrese:");
                            System.out.println("1 para crear playlist");
                            System.out.println("2 para quitar playlist");
                            System.out.println("3 para anadir una cancion a una playlist");
                            System.out.println("4 para quitar una cancion de una playlist");
                            System.out.println("5 para seguir a un artista");
                            System.out.println("6 para dejar de seguir a un artista");
                            int switchController2 = scanner.nextInt();
                            String nombrePlaylist;
                            String nombreArtista;
                            String nombreCancion;
                            switch (switchController2) {
                                case 1:
                                    System.out.println("Ingrese el nombre de la Playlist");
                                    scanner.nextLine();
                                    nombrePlaylist = scanner.nextLine();

                                    System.out.println("Sus nuevas playlists son:");

                                    usuario.addPlaylist(nombrePlaylist);
                                    System.out.println(usuario.getCliente().getPlaylistsDelUsuario());
                                    break;
                                case 2:
                                    System.out.println("A continuacion se muestran sus playlists:");
                                    System.out.println(usuario.getPlaylistsInText());
                                    System.out.println(" Ingrese el nombre de la playlist que quiere eliminar:");
                                    String nombrePlaylistAEliminar = scanner.nextLine();
                                    usuario.removePlaylist(nombrePlaylistAEliminar);
                                    break;
                                case 3:
                                    System.out.println(usuario.getPlaylistsInText());
                                    System.out.println("Ingrese el nombre de la playlist a la que quiere agregarle una canción:");
                                    nombrePlaylist = scanner.nextLine();
                                    System.out.println(adminController.getSongsService());
                                    System.out.println("Ingrese el nombre de la canción a añadir");
                                    nombreCancion = scanner.nextLine();
                                    usuario.addSongToPlaylist(nombreCancion, nombrePlaylist,adminController.getSongsService());
                                    break;
                                case 4:
                                    System.out.println(usuario.getPlaylistsInText());
                                    System.out.println("Ingrese el nombre de la playlist a la que quiere quitarle una canción:");
                                    nombrePlaylist = scanner.nextLine();
                                    System.out.println(usuario.getPlaylistContent(nombrePlaylist));
                                    System.out.println("Ingrese el nombre de la cancion a eliminar:");
                                    nombreCancion = scanner.nextLine();
                                    usuario.removeSongFromPlaylist(nombreCancion, nombrePlaylist);
                                    break;
                                case 5:
                                    System.out.println(adminController.getArtistService());
                                    System.out.println("ingrese el nombre del artista al que quiere seguir");
                                    nombreArtista = scanner.nextLine();
                                    usuario.followArtist(adminController.getArtistService(), nombreArtista);
                                    break;
                                case 6:
                                    System.out.println(usuario.getCliente().getArtistasSeguidos().toString());
                                    System.out.println("ingrese el nombre del artista al que quiere dejar de seguir");
                                    nombreArtista = scanner.nextLine();
                                    usuario.unfollowArtist(adminController.getArtistService(), nombreArtista);
                                    break;


                            }

                    }





            }}catch(InputMismatchException e){
                System.out.println("Este no es un numero valido");
                switchController=4;

            }










            //You should create a menu to ask the user what he wants to do



            //At the end, you should close the scanner

        }while(switchController>3);
        scanner.close();
    }

}