package controlescolar1;

public class Curso {
    private String nombre;
    private Materia materia1;
    private Materia materia2;
    private Materia materia3;

    public Curso() {
        nombre = "";
    }

    public Curso(String nombre, Materia m1, Materia m2, Materia m3) {
        this.nombre = nombre;
        this.materia1 = m1;
        this.materia2 = m2;
        this.materia3 = m3;
    }

    public Curso(Curso c) {
        this.nombre = c.nombre;
        this.materia1 = new Materia(c.materia1);
        this.materia2 = new Materia(c.materia2);
        this.materia3 = new Materia(c.materia3);
    }

    public int calcularCreditosTotales() {
        return materia1.getCreditos() +
               materia2.getCreditos() +
               materia3.getCreditos();
    }
}
