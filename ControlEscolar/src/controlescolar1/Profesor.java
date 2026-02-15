package controlescolar1;

public class Profesor {
    private String nombre;
    private String numeroNomina;
    private double sueldoPorHora;
    private Materia materia;

    public Profesor() {
        nombre = "";
        numeroNomina = "";
        sueldoPorHora = 0;
    }

    public Profesor(String nombre, String numeroNomina, double sueldoPorHora) {
        this.nombre = nombre;
        this.numeroNomina = numeroNomina;
        this.sueldoPorHora = sueldoPorHora;
    }

    public Profesor(Profesor p) {
        this.nombre = p.nombre;
        this.numeroNomina = p.numeroNomina;
        this.sueldoPorHora = p.sueldoPorHora;
        if (p.materia != null)
            this.materia = new Materia(p.materia);
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public double calcularSueldoSemanal() {
        if (materia != null)
            return sueldoPorHora * materia.getHorasSemanales();
        else
            return 0;
    }
}
