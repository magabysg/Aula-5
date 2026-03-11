//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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
