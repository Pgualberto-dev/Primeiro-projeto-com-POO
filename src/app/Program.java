package app;
import entities.Student;

import java.util.Locale;
import java.util.Scanner;
public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        char resp = 'S';
        while (resp == 'S') {
            System.out.println("Digite o nome do aluno:");
            String nome = sc.nextLine();
            System.out.println("Notas:");
            System.out.println("N1: ");
            double n1 = sc.nextDouble();
            System.out.println("N2: ");
            double n2 = sc.nextDouble();
            System.out.println("N3: ");
            double n3 = sc.nextDouble();

            Student student = new Student();
            student.name = nome;
            student.n1 = n1;
            student.n2 = n2;
            student.n3 = n3;
            System.out.printf("NOTA FINAL = %.2f%n", student.notaFinal());
            System.out.println(student.aprovado());

            System.out.println("Deseja continuar? (S/N)");
            resp = sc.next().charAt(0);
            sc.nextLine(); // Limpar o buffer do scanner
            resp = Character.toUpperCase(resp); // Garantir que a resposta seja maiúscula

        }
    }
}