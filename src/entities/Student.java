package entities;

public class Student {
    public String name;
    public double n1;
    public double n2;
    public double n3;

    public double notaFinal() {
        return ( n1 + n2 + n3)/3.0;
    }
    public double aprovado() {
        if (notaFinal() < 6.0) {
            System.out.println("Reprovado");
            System.out.printf("FALTARAM %.2f PONTOS%n", 6.0 - notaFinal());
            return 0.0;
        } else {
            System.out.println("Aprovado");
            System.out.printf("NOTA FINAL = %.2f%n", notaFinal());
        }
        return 0;
    }
}