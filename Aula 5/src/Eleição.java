import java.util.Scanner;

public class Eleição {

    void main() {

        Scanner sc = new Scanner(System.in);

        int numero = 18;

        IO.println("Insira sua idade:");
        int idadeUm = sc.nextInt();

        if (idadeUm >= numero) {
            IO.println("Acesso liberado, vote com conciencia!");

        } else if (idadeUm <= numero) {
            IO.println("Acesso negado! Infelismente você não pode votar no momento!");
        }
    }
}
