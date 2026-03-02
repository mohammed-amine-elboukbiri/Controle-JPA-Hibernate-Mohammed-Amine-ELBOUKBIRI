package ma.example.services;

import ma.example.entities.Client;

public class ClientService extends AbstractFacade<Client> {

    public ClientService() {
        super(Client.class);
    }
}