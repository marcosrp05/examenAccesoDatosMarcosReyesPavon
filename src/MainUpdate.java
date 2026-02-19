import models.Alumno;
import models.Curso;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainUpdate {
    public static void main(String[] args) {
        long alumnoId = 3L;
        long nuevoCursoId = 2L;

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Alumno alumno = session.get(Alumno.class, alumnoId);
            if (alumno == null) {
                throw new IllegalStateException("No existe alumno con id=" + alumnoId);
            }

            Curso nuevoCurso = session.get(Curso.class, nuevoCursoId);
            if (nuevoCurso == null) {
                throw new IllegalStateException("No existe curso con id=" + nuevoCursoId);
            }

            alumno.setCurso(nuevoCurso);
            session.merge(alumno);

            tx.commit();
            System.out.println("Curso actualizado para alumno id=" + alumnoId + " -> curso id=" + nuevoCursoId);

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}
