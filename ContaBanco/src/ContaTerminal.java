import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ContaTerminal {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("**** Bem-vindo ao cadastro de Conta Bancária ****");

        System.out.println("Por favor, digite o número da sua conta.(Somente números)!");
        int numConta = scanner.nextInt();

        System.out.println("Agora, digite a agência!");
        var agencia = scanner.next();

        System.out.println("Agora, digite o seu nome!");
        var nome = scanner.next();

        System.out.println("Perfeito. Agora digite o seu saldo!");
        var saldo = scanner.nextDouble();

        System.out.printf("Olá, %s. Obrigado por criar uma conta em nosso banco. \n Sua agência é %s, conta %s, e seu saldo R$%s já está disponível para saque. \n", nome, agencia, numConta, saldo);
        System.out.println("****************************************");
    }
}