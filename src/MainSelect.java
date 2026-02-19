import models.Alumno;
import org.hibernate.Session;

import java.util.List;

public class MainSelect {
    public static void main(String[] args) {
        //SELECT

        Session session=HibernateUtil.getSessionFactory().openSession();

        Alumno alumno=session.get(Alumno.class,1);
        if(alumno!=null){
            System.out.println("Alumno encontrado: "+alumno.toString());
        }else{
            System.out.println("alumno no encontrado");
        }

        //buscar todos
        List<Alumno> alumnos= session.createQuery("from Alumno ", Alumno.class).list();

        for (Alumno a:alumnos){
            System.out.println(a.toString());
        }

        System.out.println("---------------------------------------");
        //SentenciaPreparada1
        Long cursoId = 2L;

        List<Alumno> alumnos2 = session
                .createQuery(
                        "FROM Alumno a WHERE a.curso.id = :cursoId ORDER BY a.edad DESC",
                        Alumno.class
                )
                .setParameter("cursoId", cursoId)
                .getResultList();

        for (Alumno a : alumnos2) {
            System.out.println(a);
        }
        System.out.println("---------------------------------------");
        //SentenciaPreparada2
        String dom = "%@dam.com%"; // ejemplo de dominio

        List<Alumno> alumnos3 = session
                .createQuery(
                        "FROM Alumno a WHERE lower(a.email) LIKE :dom ORDER BY a.nombre",
                        Alumno.class
                )
                .setParameter("dom", dom.toLowerCase())
                .getResultList();

        for (Alumno a : alumnos3) {
            System.out.println(a);
        }
        System.out.println("---------------------------------------");
        //sentencia preparada3
        int minEdad = 18;

        List<Object[]> filas = session
                .createQuery(
                        "SELECT a.nombre, a.curso.nombre " +
                                "FROM Alumno a " +
                                "WHERE a.edad >= :minEdad " +
                                "ORDER BY a.nombre",
                        Object[].class
                )
                .setParameter("minEdad", minEdad)
                .getResultList();

        for (Object[] f : filas) {
            String nombreAlumno = (String) f[0];
            String nombreCurso = (String) f[1];
            System.out.println(nombreAlumno + " - " + nombreCurso);
        }

        System.out.println("---------------------------------------");

        //senetenciaprepara4
        String nivel = "Basico";

        List<AlumnoCursoDTO> lista = session
                .createQuery(
                        "SELECT new AlumnoCursoDTO(a.nombre, a.edad, a.curso.nombre) " +
                                "FROM Alumno a " +
                                "WHERE a.curso.nivel = :nivel " +
                                "ORDER BY a.edad DESC",
                        AlumnoCursoDTO.class
                )
                .setParameter("nivel", nivel)
                .getResultList();

        for (AlumnoCursoDTO dto : lista) {
            System.out.println(dto);
        }

    }
}
