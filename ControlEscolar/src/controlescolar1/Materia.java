package controlescolar1;

public class Materia {
    private String nombre;
    private String clave;
    private int creditos;
    private int horasSemanales;

    public Materia() {
        nombre = "";
        clave = "";
        creditos = 0;
        horasSemanales = 0;
    }

    public Materia(String nombre, String clave, int creditos, int horasSemanales) {
        this.nombre = nombre;
        this.clave = clave;
        this.creditos = creditos;
        this.horasSemanales = horasSemanales;
    }

    public Materia(Materia m) {
        this.nombre = m.nombre;
        this.clave = m.clave;
        this.creditos = m.creditos;
        this.horasSemanales = m.horasSemanales;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }
}
