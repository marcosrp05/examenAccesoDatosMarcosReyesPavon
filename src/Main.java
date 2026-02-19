import models.Alumno;
import models.Curso;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Curso curso = session.get(Curso.class, 3L);
            if (curso == null) {
                curso = new Curso();
                curso.setNombre("Java");
                curso.setNivel("Basico");
                session.persist(curso);
                session.flush();
            }

            Alumno alumno = new Alumno("Marcos", "marcos@gmail.com", 20, curso);
            session.persist(alumno);

            tx.commit();
            System.out.println("Alumno guardado: " + alumno.getNombre());

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }

        HibernateUtil.shutdown();
    }
}
