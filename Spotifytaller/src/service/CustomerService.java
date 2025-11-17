package service;

import model.Artist;
import model.Customer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CustomerService implements Serializable {
    private List<Customer> listaDeClientes;

    public CustomerService() {
        this.listaDeClientes = new ArrayList<Customer>();
    }

    public List<Customer> getListaDeClientes() {
        return Collections.unmodifiableList(listaDeClientes);
    }

    public void addToList(String nombre,String apellido, String usuario, String contrasena,int edad){
        Customer nuevoCliente=new Customer(nombre,apellido,usuario,contrasena,edad);
        listaDeClientes.add(nuevoCliente);}
    public void removeCustomerFromId(UUID ClienteId){
        boolean seEliminoAlgo = false;
        for(Customer clienteAChequear: listaDeClientes){
            if(clienteAChequear.getId().equals(ClienteId)){
                listaDeClientes.remove(clienteAChequear);
                seEliminoAlgo=true;
                break;

            }
        }
        if(!seEliminoAlgo){
            System.out.println("no se encontro un cliente con ese id");
        }
    }

    @Override
    public String toString() {
        return null;
    }

    public void deleteArtistFromFollowersOfAllCustomers(UUID idBuscado) {
        for (Customer c:listaDeClientes){
            for(Artist a:c.getArtistasSeguidos()){
                if(a.getId().equals(idBuscado)){
                    c.removeFromFollows(a);
                }
            }
        }


    }
    //public void getFormatoreporte;
}