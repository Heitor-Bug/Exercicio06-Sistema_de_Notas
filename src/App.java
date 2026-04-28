// Nome: Heitor Afonso Vieira de Almeida
// Matrícula: 1261947346

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        double[] notas = new double[5]; 

        System.out.println("=== Sistema de Notas ===");
        System.out.println("Digite a nota do aluno 1: ");
        notas[0] = leia.nextDouble();
        System.out.println("Digite a nota do aluno 2: ");
        notas[1] = leia.nextDouble();
        System.out.println("Digite a nota do aluno 3: ");
        notas[2] = leia.nextDouble();
        System.out.println("Digite a nota do aluno 4: ");
        notas[3] = leia.nextDouble();
        System.out.println("Digite a nota do aluno 5: ");
        notas[4] = leia.nextDouble();

        mostrarNotas(notas);
        System.out.printf("\nMédia da turma: %.2f",calcularMedia(notas));
        System.out.println("\nMaior nota: "+calcularMaior(notas));
        System.out.println("Alunos aprovados: "+contarAprovados(notas));
    }

    public static void mostrarNotas(double notas[]){
        System.out.println("--- Notas da Turma ---");
        System.out.println("Aluno 1: "+notas[0]);
        System.out.println("Aluno 2: "+notas[1]);
        System.out.println("Aluno 3: "+notas[2]);
        System.out.println("Aluno 4: "+notas[3]);
        System.out.println("Aluno 5: "+notas[4]);
    }

    public static double calcularMedia(double notas[]){
        double soma = 0;
        double media;

        for (int i = 0; i < notas.length; i++) {
            soma = soma + notas[i];
        }
        media = (double) soma / notas.length;
        return media;
    }

    public static double calcularMaior(double notas[]){
        double maior = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]>=maior) {
                maior = notas[i];
            }
        }
        return maior;
    }

    public static int contarAprovados(double notas[]){
        int aprovados=0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]>=6.0) {
                aprovados = aprovados + 1;
            }
        }
        return aprovados;
    }
}
