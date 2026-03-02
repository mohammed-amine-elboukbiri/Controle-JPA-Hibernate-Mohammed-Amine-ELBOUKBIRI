package ma.example.services;

import ma.example.entities.Assurance;
import ma.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AssuranceService extends AbstractFacade<Assurance> {

    public AssuranceService() {
        super(Assurance.class);
    }

    public List<Assurance> findAssuByType(String type) {
        Session session = null;
        Transaction tran = null;
        List<Assurance> assurances = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tran = session.beginTransaction();

            assurances = session.createNamedQuery("findAssuByType", Assurance.class)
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
        return assurances;
    }

}
