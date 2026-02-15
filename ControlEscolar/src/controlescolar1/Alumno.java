package controlescolar1;

public class Alumno {
    private String matricula;
    private String nombre;
    private int edad;
    private Curso curso;

    public Alumno() {
        matricula = "";
        nombre = "";
        edad = 0;
    }

    public Alumno(String matricula, String nombre, int edad, Curso curso) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.edad = edad;
        this.curso = curso;
    }

    public Alumno(Alumno a) {
        this.matricula = a.matricula;
        this.nombre = a.nombre;
        this.edad = a.edad;
        this.curso = new Curso(a.curso);
    }
}
