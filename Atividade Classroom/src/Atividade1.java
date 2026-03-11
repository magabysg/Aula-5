import java.util.Scanner;

public class Atividade1 {

    void main() {

        Scanner sc = new Scanner(System.in);

        double compra;
        boolean vip = true;
        boolean cliente = false;

        IO.println("Informe o valor da sua compra:");
        int valor =sc.nextInt();

        if (compra > 200 & vip == true){
            IO.println("Você ganhou desconto de 20% no valor da sua compra!!");
        } else if (compra > 200 & vip == false) {
            IO.println("Você ganhou 10% de desconto na sua compra!");
        } else if (compra < 200 & vip == true) {
            IO.println("Você ganhou 5% de desconto");

        }
        {

        }
        {

        }

    }
}
