package fet.edu;

public class Main {
    public static void main(String[] args) {

        Curso c1 = new Curso();
        c1.setTitulo("Algebra");
        c1.setObjetivo("Aprender Matrices");
        c1.setNotaFinal(5);

        Curso c2 = new Curso("Ingles", "Hablar", 3.54);
        Curso c3 = new Curso("Poo");
        Curso c4 = new Curso("Física");
        Curso c5 = new Curso("Física", "Aprender Newton", 1.5);

//        System.out.println("------ Objeto c1 -------");
//        System.out.println(c1.imprimirClase());
//
//        System.out.println("------ Objeto c2 -------");
//        System.out.println(c2.imprimirClase());
//
//        System.out.println("------ Objeto c3 -------");
//        System.out.println(c3.imprimirClase());
//
//        System.out.println("------ Objeto c4 -------");
//        System.out.println(c4.imprimirClase());

        System.out.println("------ Objeto c5 -------");
        System.out.println(c5.imprimirClase());

        c5.setNotaFinal(4.1);
        c5.setNotaFinal(3.1);
        c5.setNotaFinal(5);

        System.out.println("------ Objeto c5 modificado -------");
        System.out.println(c5.imprimirClase());

        System.out.println("------ el titulo objeto c5  -------");
        System.out.println(c5.getTitulo() + " Nota: " + c5.getNotaFinal());

    }
}