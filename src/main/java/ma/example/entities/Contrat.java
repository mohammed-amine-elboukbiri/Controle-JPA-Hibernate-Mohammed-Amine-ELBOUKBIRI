package ma.example.entities;
import org.hibernate.annotations.GeneratorType;
import javax.persistence.*;
import java.util.Date;

@Entity

@NamedQueries({
        @NamedQuery(name = "findContByCin", query = "select c from Contrat c where c.client.cin = :cin"),
        @NamedQuery(name = "findContByType", query = "select c from Contrat c where c.assurance.type = :type"),
        @NamedQuery(name = "findContByDate", query = "select c from Contrat c where c.dateDebut = :d1")

})


public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Temporal(TemporalType.DATE)
    private Date dateFin;

    @Enumerated(EnumType.STRING)
    private StatutContrat statut;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Assurance assurance;

    public Contrat() {
    }

    public Contrat(Date dateDebut, Date dateFin, StatutContrat statut, Client client, Assurance assurance) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.client = client;
        this.assurance = assurance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }
}
