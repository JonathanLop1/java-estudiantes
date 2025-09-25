package com.mycompany.facade;

import com.mycompany.dao.CursoDAO;
import com.school.dao.EstudianteDAO;
import com.school.dao.ProfesorDAO;
import com.mycompany.modelo.Curso;
import com.mycompany.modelo.CursoEstudiante;
import com.mycompany.modelo.Estudiante;
import com.school.model.Profesor;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Fachada que centraliza las operaciones para la UI.
 * - Asegúrate que tus DAOs y modelos están en los paquetes mostrados.
 */
public class SchoolFacade {

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final ProfesorDAO profesorDAO = new ProfesorDAO();
    private final CursoDAO cursoDAO = new CursoDAO();

    // ----------------- ESTUDIANTES -----------------
    public void agregarEstudiante(Estudiante e) {
        estudianteDAO.insertar(e);
    }

    public void agregarEstudiante(String nombre) {
        estudianteDAO.insertar(new Estudiante(nombre));
    }

    public List<Estudiante> listarEstudiantes() {
        return estudianteDAO.getAll();
    }

    public Estudiante obtenerEstudiantePorId(int id) {
        return estudianteDAO.getById(id);
    }

    // ----------------- PROFESORES -----------------
    public void agregarProfesor(Profesor p) {
        profesorDAO.insertar(p);
    }

    public void agregarProfesor(String nombre) {
        profesorDAO.insertar(new Profesor(nombre));
    }

    public List<Profesor> listarProfesores() {
        return profesorDAO.getAll();
    }

    public Profesor obtenerProfesorPorId(int id) {
        return profesorDAO.getById(id);
    }

    // ----------------- CURSOS -----------------
    public void agregarCurso(Curso c) {
        cursoDAO.insertar(c);
    }

    public List<Curso> listarCursos() {
        return cursoDAO.getAll();
    }

    public Curso obtenerCursoPorId(int id) {
        // Si tu CursoDAO tiene getById, úsalo; si no, filtramos getAll
        List<Curso> all = cursoDAO.getAll();
        return all.stream().filter(cx -> cx.getId() == id).findFirst().orElse(null);
    }

    // ----------------- ASIGNACIÓN / NOTAS -----------------
    /**
     * Asigna una sola nota (se guarda en nota1 y las otras quedan null/0).
     */
    public void asignarEstudianteACurso(Curso curso, Estudiante est, double nota) {
        if (curso == null || est == null) return;
        cursoDAO.asignarEstudianteConNotas(curso.getId(), est.getId(), nota, 0.0, 0.0);
    }

    /**
     * Asigna o actualiza las 3 notas del estudiante en el curso.
     */
    public void asignarEstudianteACurso(Curso curso, Estudiante est, double n1, double n2, double n3) {
        if (curso == null || est == null) return;
        cursoDAO.asignarEstudianteConNotas(curso.getId(), est.getId(), n1, n2, n3);
    }

    /**
     * Devuelve una lista lista de strings ya formateados (para mostrar en UI)
     * con: "Estudiante | n1 | n2 | n3 | promedio".
     */
    public List<String> listarNotasDeCursoFormateado(int idCurso) {
        List<CursoEstudiante> rows = cursoDAO.getEstudiantesPorCurso(idCurso);
        return rows.stream().map(row -> {
            Estudiante est = estudianteDAO.getById(row.getIdEstudiante());
            String nombre = (est != null) ? est.getNombre() : ("ID:" + row.getIdEstudiante());
            double n1 = row.getNota1();
            double n2 = row.getNota2();
            double n3 = row.getNota3();
            double promedio = Math.round(((n1 + n2 + n3) / 3.0) * 100.0) / 100.0;
            return nombre + " | N1: " + n1 + " | N2: " + n2 + " | N3: " + n3 + " | Prom: " + promedio;
        }).collect(Collectors.toList());
    }

    /**
     * Si prefieres devolver los objetos CursoEstudiante directamente:
     */
    public List<CursoEstudiante> listarNotasDeCursoRaw(int idCurso) {
        return cursoDAO.getEstudiantesPorCurso(idCurso);
    }
}
