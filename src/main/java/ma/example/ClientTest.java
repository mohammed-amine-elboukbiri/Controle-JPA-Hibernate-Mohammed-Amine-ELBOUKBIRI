package ma.example;

import ma.example.entities.Client;
import ma.example.services.ClientService;



/**
 * Hello world!
 *
 */
public class ClientTest
{
    public static void main( String[] args )
    {
        ClientService cservi = new ClientService();

        Client c1 = new Client("BB231982", "Amine", "EL BOUKBIRI" , "amine@gmail.com" , "0777208828" );
        Client c2 = new Client("CC278198", "Othman", "EL Matlini" , "othman@gmail.com" , "0666298716" );

        cservi.create(c1);
        cservi.create(c2);

        System.out.println(cservi.findAll());

    }
}
