package ma.example;

import ma.example.util.HibernateUtil;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        HibernateUtil.getSessionFactory().openSession();
    }
}
