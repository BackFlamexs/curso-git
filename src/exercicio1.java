package Exercicio1;
import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Saldos iniciais
        double saldoConta = 500;
        double saldoPoupanca = 100;
        double valorDeposito;
        double valorSaque;
        boolean continuar = true;
        int opcao;
        
        do {
            System.out.println("======= MENU BANCARIO =======");
            System.out.println("1 - Ver saldo da conta corrente");
            System.out.println("2 - Depositar na conta corrente");
            System.out.println("3 - Sacar da conta corrente");
            System.out.println("4 - Transferir para poupança");
            System.out.println("5 - Ver saldo da poupança");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = entrada.nextInt();
            
            if (opcao == 0) {
                continuar = false;
                System.out.println("Programa finalizado.");
            } else if (opcao == 1) {
                System.out.println("Valor da conta:" + saldoConta);
            } else if (opcao == 2) {
                System.out.print("Digite um valor em reais: ");
                valorDeposito = entrada.nextDouble();
                saldoConta += valorDeposito;
                System.out.printf("Seu saldo apos o deposito: R$ %.2f%n", saldoConta);
            } else if (opcao == 3) {
                System.out.println("Seu saldo atual:" + saldoConta + "\nQual valor sera sacado?");
                valorSaque = entrada.nextDouble();
                if (saldoConta >= valorSaque) {
                    saldoConta -= valorSaque;
                    System.out.println("O saldo atual apos o saqui: " + saldoConta);
                } else {System.out.println("Voce nao tem saldo suficiente para poder efetuar o saque!!");}
            } else if (opcao == 4) {
                System.out.println("Qual valor gostaria de transferir para a poupanca?" + "\n\nSeu saldo atual da conta corrente: " + saldoConta);
                valorSaque = entrada.nextDouble();
                if ( saldoConta >= valorSaque) {
                saldoPoupanca += valorSaque;
                saldoConta -= valorSaque;
                System.out.println("Seu saldo da poupanca apos o deposito " + saldoPoupanca);
                } else {System.out.println("Voce nao pode fazer essa transferencia pois nao tem dinheiro suficiente na conta!!");}
            } else if (opcao == 5) {
                System.out.println("Seu saldo da poupanca: " + saldoPoupanca);
            } else {
                System.out.println("Opção inválida!");
            }
            
            System.out.println(); // só pra dar espaço entre uma operação e outra
            
        } while (continuar);
        
        entrada.close();
    }
    }
    
}
