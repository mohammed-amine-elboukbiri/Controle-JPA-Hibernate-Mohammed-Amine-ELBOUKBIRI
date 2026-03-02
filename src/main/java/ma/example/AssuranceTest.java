package ma.example;


import ma.example.entities.Assurance;
import ma.example.services.AssuranceService;

import java.util.List;

/**
 * Hello world!
 *
 */
public class AssuranceTest  {
    public static void main( String[] args )
    {
        AssuranceService aservi = new AssuranceService();

        Assurance a1 = new Assurance("type 1", 200.0, "total");
        Assurance a2 = new Assurance("type 2", 400.00, "partielle");

        aservi.create(a1);
        aservi.create(a2);

        System.out.println(aservi.findAll());

        System.out.println("Test methode find assurance par type");
        List<Assurance> assurances = aservi.findAssuByType("type 1");
        for ( Assurance a : assurances ) {
            System.out.println("la couverture de l'assurance est " +a.getCouverture());
            System.out.println("la type de l'assurance est " +a.getType());
            System.out.println("la montant de l'assurance est " +a.getMontant());
        }




    }
}
