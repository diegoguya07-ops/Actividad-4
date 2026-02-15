package controlescolar1;

public class main {

    public static void main(String[] args) {

        Materia m1 = new Materia("Matematicas", "MAT101", 5, 4);
        Materia m2 = new Materia("Programacion", "PRO102", 6, 5);
        Materia m3 = new Materia("Fisica", "FIS103", 4, 3);

        Curso curso = new Curso("Ingenieria 1", m1, m2, m3);


        Profesor profesor = new Profesor("Carlos", "N123", 150);
        profesor.setMateria(m2);

        System.out.println("Creditos del curso: " + curso.calcularCreditosTotales());
        System.out.println("Sueldo semanal del profesor: " + profesor.calcularSueldoSemanal());
    }
}
