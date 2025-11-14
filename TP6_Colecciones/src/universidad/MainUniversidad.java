package universidad;

public class MainUniversidad {
    public static void main(String[] args) {

        Universidad uni = new Universidad("UTN Ficticia");

        // 1. Crear al menos 3 profesores y 5 cursos.
        Profesor p1 = uni.agregarProfesor("Ana García", "P001");
        Profesor p2 = uni.agregarProfesor("Carlos Pérez", "P002");
        Profesor p3 = uni.agregarProfesor("Lucía Gómez", "P003");

        Curso c1 = uni.agregarCurso("CUR-01", "Programación 2");
        Curso c2 = uni.agregarCurso("CUR-02", "Base de Datos");
        Curso c3 = uni.agregarCurso("CUR-03", "Probabilidad y Estadística");
        Curso c4 = uni.agregarCurso("CUR-04", "Arquitectura de Computadoras");
        Curso c5 = uni.agregarCurso("CUR-05", "Sistemas Operativos");

        // 3. Asignar profesores a cursos
        uni.asignarProfesorACurso("P001", "CUR-01");
        uni.asignarProfesorACurso("P001", "CUR-02");
        uni.asignarProfesorACurso("P002", "CUR-03");
        uni.asignarProfesorACurso("P003", "CUR-04");
        uni.asignarProfesorACurso("P003", "CUR-05");

        // 4. Listar cursos con su profesor
        System.out.println("=== CURSOS Y SU PROFESOR ===");
        for (Curso c : uni.getCursos()) {
            System.out.println(c);
        }

        // 4. Profesores con sus cursos
        System.out.println("\n=== PROFESORES Y SUS CURSOS ===");
        for (Profesor p : uni.getProfesores()) {
            System.out.println(p);
            for (Curso c : p.getCursosDictados()) {
                System.out.println("   - " + c.getNombre() + " (" + c.getCodigo() + ")");
            }
        }

        // 5. Cambiar el profesor de un curso y verificar sincronización.
        System.out.println("\n=== CAMBIAR PROFESOR DE CUR-01 A P003 ===");
        uni.asignarProfesorACurso("P003", "CUR-01");

        System.out.println("Curso CUR-01 luego del cambio: " + uni.buscarCursoPorCodigo("CUR-01"));

        System.out.println("\nProfesores y sus cursos luego del cambio:");
        for (Profesor p : uni.getProfesores()) {
            System.out.println(p);
            for (Curso c : p.getCursosDictados()) {
                System.out.println("   - " + c.getNombre() + " (" + c.getCodigo() + ")");
            }
        }

        // 6. Remover un curso y confirmar que ya no aparece en la lista del profesor.
        System.out.println("\n=== REMOVER CURSO CUR-05 ===");
        uni.removerCurso("CUR-05");

        System.out.println("Cursos después de remover CUR-05:");
        for (Curso c : uni.getCursos()) {
            System.out.println(c);
        }

        System.out.println("\nProfesores y sus cursos luego de remover CUR-05:");
        for (Profesor p : uni.getProfesores()) {
            System.out.println(p);
            for (Curso c : p.getCursosDictados()) {
                System.out.println("   - " + c.getNombre() + " (" + c.getCodigo() + ")");
            }
        }

        // 7. Remover un profesor y dejar profesor = null en los cursos.
        System.out.println("\n=== REMOVER PROFESOR P002 ===");
        uni.removerProfesor("P002");

        System.out.println("Cursos luego de remover al profesor P002:");
        for (Curso c : uni.getCursos()) {
            System.out.println(c);
        }

        // 8. Reporte: cursos por profesor
        System.out.println("\n=== REPORTE: CANTIDAD DE CURSOS POR PROFESOR ===");
        for (Profesor p : uni.getProfesores()) {
            System.out.println(p.getNombre() + " dicta " + p.getCursosDictados().size() + " curso(s).");
        }
    }
}
