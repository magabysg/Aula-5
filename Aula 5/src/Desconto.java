import java.util.Scanner;

public class Desconto {

    void main(){

        Scanner sc = new Scanner(System.in);

        int cem = 100;
        int cinco = 500;

        IO.println("Informe o preço do produto:");
        int produto = sc.nextInt();

        if (produto <= cem) {
            IO.println("Produto sem desconto, prossiga com a compra.");

        } else if (produto >= cem & produto <= cinco) { double x = produto * 0.10;
            IO.println("Desconto adiquirido! Pagar compra.");
            IO.println(x);

        } else if (produto >= cinco) { double y = produto * 0.20;
            IO.println("Desconto adiquirido! Pagar compra.");
            IO.println(y);


        }
    }
}


