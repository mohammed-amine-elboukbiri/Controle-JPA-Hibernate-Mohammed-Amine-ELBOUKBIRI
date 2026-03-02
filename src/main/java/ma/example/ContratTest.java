package ma.example;

import ma.example.entities.Assurance;
import ma.example.entities.Contrat;
import ma.example.entities.StatutContrat;
import ma.example.services.AssuranceService;
import ma.example.services.ClientService;
import ma.example.services.ContratService;
import ma.example.ContratTest;
import ma.example.AssuranceTest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static ma.example.entities.StatutContrat.ACTIF;

/**
 * Hello world!
 *
 */
public class ContratTest {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        ContratService conservi = new ContratService();
        ClientService cservi = new ClientService();
        AssuranceService aservi = new AssuranceService();

        Contrat con1 = new Contrat(sdf.parse("1975-07-22"), null, null, cservi.findById(1), aservi.findById(1));
        Contrat con2 = new Contrat(sdf.parse("1970-06-12"), sdf.parse("1978-01-28"), null, cservi.findById(2), aservi.findById(2));

//        conservi.create(con1);
//        conservi.create(con2);

        System.out.println(conservi.findAll());


        System.out.println("Test de la methode find contrat par cin");
        List<Contrat> contrats = conservi.findContByCin("BB231982");
        for (Contrat c : contrats) {
            System.out.println("La date de debut du contat est " + c.getDateDebut());
            System.out.println("La date de fin du contat est " + c.getDateFin());
            System.out.println("La status de debut du contat est " + c.getStatut());
        }

        System.out.println("Test de la methode find contrat par type");
        List<Contrat> contratss = conservi.findContByType("type 1");
        for (Contrat c : contratss) {
            System.out.println("La date de debut du contat est " + c.getDateDebut());
            System.out.println("La date de fin du contat est " + c.getDateFin());
            System.out.println("La status de debut du contat est " + c.getStatut());
        }

        System.out.println("Test de la methode find contrat par date");
        List<Contrat> contratsss = conservi.findContByDate(sdf.parse("1975-07-22"));
        for (Contrat c : contratsss) {
            System.out.println("La date de debut du contat est " + c.getDateDebut());
            System.out.println("La date de fin du contat est " + c.getDateFin());
            System.out.println("La status de debut du contat est " + c.getStatut());
        }



    }

}
