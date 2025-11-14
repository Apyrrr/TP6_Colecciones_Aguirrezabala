package universidad;

import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String nombre;
    private String legajo;
    private List<Curso> cursosDictados;

    public Profesor(String nombre, String legajo) {
        this.nombre = nombre;
        this.legajo = legajo;
        this.cursosDictados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getLegajo() {
        return legajo;
    }

    public List<Curso> getCursosDictados() {
        // devolvemos una copia para no exponer la lista interna
        return new ArrayList<>(cursosDictados);
    }

    // Se usa solo desde Curso / Universidad para mantener la relación
    protected void agregarCursoInterno(Curso c) {
        if (!cursosDictados.contains(c)) {
            cursosDictados.add(c);
        }
    }

    protected void removerCursoInterno(Curso c) {
        cursosDictados.remove(c);
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", legajo='" + legajo + '\'' +
                '}';
    }
}
