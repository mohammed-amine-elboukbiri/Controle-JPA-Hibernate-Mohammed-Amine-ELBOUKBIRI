package ma.example.entities;

import javax.persistence.*;
import java.util.List;

@Entity

@NamedQuery(name = "findAssuByType", query = "select a from Assurance a where a.type = :type")

public class Assurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String type;
    private double montant;
    private String couverture;

    @OneToMany(mappedBy = "assurance", fetch = FetchType.EAGER)
    private List<Contrat> contrats;

    public Assurance() {
    }

    public Assurance(String type, double montant, String couverture) {
        this.type = type;
        this.montant = montant;
        this.couverture = couverture;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCouverture() {
        return couverture;
    }

    public void setCouverture(String couverture) {
        this.couverture = couverture;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public List<Contrat> getContrats() {
        return contrats;
    }
}