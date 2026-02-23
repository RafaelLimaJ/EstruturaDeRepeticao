import java.util.Scanner;

public class EstruturaDeRepetiçao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        String NomeDeUsuario = sc.nextLine();

        System.out.print("Digite um número positivo: ");
        int n = sc.nextInt();

        if (n >= 0) {

            System.out.println("\nCrescente");
            for (int i = 0; i <= n; i++) {
                System.out.print(i + " ");
            }

            System.out.println("\nDecrescente");
            int contador = n;
            while (contador >= 0) {
                System.out.print(contador + " ");
                contador--;
            }

            System.out.println("\nResultado do Nome");
            if (NomeDeUsuario.length() > 6) {
                for (int i = 0; i < n; i++) {
                    System.out.println((i + 1) + " - " + NomeDeUsuario);
                }
            } else {
                System.out.println(NomeDeUsuario);
            }

        } else {
            System.out.println("Número inválido! Por favor, insira um número maior ou igual a zero.");
        }

        sc.close();
    }
}