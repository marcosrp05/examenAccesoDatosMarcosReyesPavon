import models.Alumno;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainDelete {
    public static void main(String[] args) {
        //DELETE
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            // Recuperar alumno
            Alumno alumno = session.get(Alumno.class, 1L);

            if (alumno != null) {
                // Eliminar alumno
                session.remove(alumno);
                tx.commit();

                System.out.println("Alumno eliminado");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
