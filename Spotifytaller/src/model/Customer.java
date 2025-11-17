package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer {
    private UUID id;
    private String username;
    private String password;
    private String name;
    private String lastName;
    int age;
    List<Playlist> playlistsDelUsuario;
    List<Artist>artistasSeguidos;

    public Customer( String username, String password, String name, String lastName, int age) {
        this.id = UUID.randomUUID();
        this.username = username;
        this.password = password;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.playlistsDelUsuario =new ArrayList<Playlist>();
        this.artistasSeguidos=new ArrayList<Artist>();

    }
    public Customer() {
        this.id = UUID.randomUUID();
        this.username = "UNKNOWN";
        this.password = "UNKNOWN";
        this.name = "UNKNOWN";
        this.lastName = "UNKNOWN";
        this.age = 0;
        this.playlistsDelUsuario = new ArrayList<Playlist>();
        this.artistasSeguidos=new ArrayList<Artist>();
    }


    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public List< Artist> getArtistasSeguidos() {return artistasSeguidos ;}

    public void setId(UUID id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Playlist> getPlaylistsDelUsuario() {
        return playlistsDelUsuario;
    }

    public void setPlaylistsDelUsuario(List<Playlist> playlistsDelUsuario) {
        this.playlistsDelUsuario = playlistsDelUsuario;
    }
    public void addToFollows(Artist artista){
        artistasSeguidos.add(artista);
    }
    public void removeFromFollows(Artist artista){
        artistasSeguidos.remove(artista);
    }
    public void addToCustomerPlaylists(Playlist playlist){
        playlistsDelUsuario.add(playlist);
    }
    public void removeFromCustomerPlaylists(Playlist playlist){
        playlistsDelUsuario.remove(playlist);
    }


    @Override
    public String toString() {
        return "Cliente: " +
                " - id: " + id +
                " - nombre de usuario: " + username + '\'' +
                " - contraseña: " + password + '\'' +
                " - nombre: " + name + '\'' +
                " - apellido: " + lastName + '\'' +
                " - edad: " + age + '\'' +
                " - playlistsDelUsuario: " + playlistsDelUsuario +
                '}';
    }

    public void setAge(int age) {
        this.age = age;
    }
}
