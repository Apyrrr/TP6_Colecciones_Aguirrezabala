package universidad;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; // 1 profesor, muchos cursos

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    // Mantiene la relación bidireccional sincronizada
    public void asignarProfesor(Profesor nuevoProfesor) {
        if (this.profesor == nuevoProfesor) {
            return; // nada que hacer
        }

        // Si tenía un profesor antes, lo removemos de su lista
        if (this.profesor != null) {
            this.profesor.removerCursoInterno(this);
        }

        // Asignamos el nuevo
        this.profesor = nuevoProfesor;

        // Y registramos este curso en el nuevo profesor
        if (nuevoProfesor != null) {
            nuevoProfesor.agregarCursoInterno(this);
        }
    }

    @Override
    public String toString() {
        return "Curso{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", profesor=" + (profesor != null ? profesor.getNombre() : "Sin profesor") +
                '}';
    }
}
