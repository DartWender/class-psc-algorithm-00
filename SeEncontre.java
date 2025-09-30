import java.util.Scanner;

public class SeEncontre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definindo a sala correta
        int salaCorreta = 101;

        System.out.print("Digite o número da sala: ");
        int numeroSala = sc.nextInt();

        if (numeroSala == salaCorreta) {
            System.out.println("Você está no caminho certo.");
        } else {
            System.out.println("Você está perdido(a), se encontre.");
        }

        sc.close();
    }
}
