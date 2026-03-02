package ma.example.services;

import ma.example.entities.Assurance;
import ma.example.entities.Contrat;
import ma.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class ContratService extends AbstractFacade<Contrat> {

    public ContratService() {
        super(Contrat.class);
    }

    public List<Contrat> findContByCin(String cin) {
        Session session = null;
        Transaction tran = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tran = session.beginTransaction();

            contrats = session.createNamedQuery("findContByCin", Contrat.class)
                    .setParameter("cin", cin)
                    .list();

            tran.commit();

        } catch (Exception e) {
            if (tran != null) {
                tran.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return contrats;
    }

    public List<Contrat> findContByType(String type) {
        Session session = null;
        Transaction tran = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tran = session.beginTransaction();

            contrats = session.createNamedQuery("findContByType", Contrat.class)
                    .setParameter("type", type)
                    .list();

            tran.commit();

        } catch (Exception e) {
            if (tran != null) {
                tran.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return contrats;
    }

    public List<Contrat> findContByDate(Date d1) {
        Session session = null;
        Transaction tran = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tran = session.beginTransaction();

            contrats = session.createNamedQuery("findContByDate", Contrat.class)
                    .setParameter("d1", d1)
                    .list();

            tran.commit();

        } catch (Exception e) {
            if (tran != null) {
                tran.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return contrats;
    }

}
