package fet.edu;

public class Curso {
    private String titulo;
    private String objetivo;
    private double notaFinal;

    public Curso() {
    }

    public Curso(String titulo) {
        this.titulo = titulo;
    }

    public Curso(String titulo, String objetivo, double notaFinal) {
        this.titulo = titulo;
        this.objetivo = objetivo;
        this.notaFinal = notaFinal;
    }

    public String imprimirClase(){
        return "El titulo es: " + titulo + " El objetivo es: " + objetivo
                + " Nota final: " + notaFinal;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }


}
