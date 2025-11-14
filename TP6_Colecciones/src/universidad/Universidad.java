package universidad;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    // 2) Agregar profesores y cursos a la universidad
    public Profesor agregarProfesor(String nombre, String legajo) {
        Profesor p = new Profesor(nombre, legajo);
        this.profesores.add(p);
        return p;
    }

    public Curso agregarCurso(String codigo, String nombre) {
        Curso c = new Curso(codigo, nombre);
        this.cursos.add(c);
        return c;
    }

    // 3) Asignar profesores a cursos usando asignarProfesorACurso(...)
    public void asignarProfesorACurso(String legajo, String codigoCurso) {
        Profesor prof = buscarProfesorPorLegajo(legajo);
        Curso curso = buscarCursoPorCodigo(codigoCurso);

        if (curso != null) {
            curso.asignarProfesor(prof); // si prof es null, deja el curso sin profesor
        }
    }

    public Profesor buscarProfesorPorLegajo(String legajo) {
        for (Profesor p : profesores) {
            if (p.getLegajo().equals(legajo)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    // 6) Remover un curso y confirmar que ya no aparece en la lista del profesor.
    public boolean removerCurso(String codigoCurso) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        if (curso != null) {
            if (curso.getProfesor() != null) {
                curso.asignarProfesor(null); // lo desasocia del profesor
            }
            return cursos.remove(curso);
        }
        return false;
    }

    // 7) Remover un profesor y dejar profesor = null en los cursos que dictaba
    public boolean removerProfesor(String legajo) {
        Profesor prof = buscarProfesorPorLegajo(legajo);
        if (prof != null) {
            for (Curso c : cursos) {
                if (c.getProfesor() == prof) {
                    c.asignarProfesor(null);
                }
            }
            return profesores.remove(prof);
        }
        return false;
    }

    public List<Profesor> getProfesores() {
        return new ArrayList<>(profesores);
    }

    public List<Curso> getCursos() {
        return new ArrayList<>(cursos);
    }
}
