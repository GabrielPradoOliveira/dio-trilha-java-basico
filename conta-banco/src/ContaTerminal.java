import java.util.Scanner;
public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        int numero;
        String agencia, nomeCliente;
        double saldo;
        //Conhecer e importar a classse Scanner
        Scanner scanner = new Scanner(System.in);

        //Exibir mensagem para o usuario
        System.out.println("Digite o numero da conta: ");
        numero = scanner.nextInt();

        System.out.println("Digite o numero da agencia: ");
        agencia = scanner.next();

        System.out.println("Digite o seu nome: ");
        nomeCliente = scanner.next();

        System.out.println("Digite o seu saldo: ");
        saldo = scanner.nextDouble();

        //Obter pela scanner os valores digitados no terminal
        
        //Exibir a mensagem conta criada
        System.out.println("Ola " + nomeCliente + " obrigado por criar uma conta em nosso banco, sua agencia é " + agencia + " conta " + numero +
            " e seu saldo " + saldo + " já está disponível para saque ");

    }
}
