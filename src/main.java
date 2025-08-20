
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double saldo = 50.00;
        double saldo1 = 0;
        double passagem = 4.40;
        double valorTransferir;
        double valorAdicionar;
        double outroBilhete;
        boolean continuar = true;
        double opcao;
        // nova varoavel para teste no git 
        
        do {
            System.out.println("========== MENU DE TRANSPORTE ==========");
            System.out.println("1 - Ver saldo de creditos");
            System.out.println("2 - Carregar creditos");
            System.out.println("3 - Pagar passagem");
            System.out.println("4 - Transferir creditos");
            System.out.println("0 - Sair do menu");
            System.out.println("========== ESCOLHA UMA OPCAO ENTRE 0 E 4 ========== ");
            
            
            opcao = entrada.nextDouble();
            
            if (opcao == 0 ) {
                continuar = false;
                System.out.println("Programa finalizado, rode ele novamente");
            } else if (opcao == 1 ) {
                System.out.println("Saldo no seu bilhete: " + saldo + "\n\n\n");
            } else if (opcao == 2 ) {
                 System.out.println("Saldo no seu bilhete: " + saldo + "\n\nQuanto gostaria de colocar de credito no bilhete?");
                 valorAdicionar = entrada.nextDouble();
                 saldo += valorAdicionar;
                 System.out.println("Saldo apos colocar credito no bilhete: R$ " + saldo);   
            } else if (opcao == 3 ) {
                if ( saldo >= passagem ) {
                    saldo -= passagem;
                    System.out.println("Passagem liberada, seu novo saldo: " + saldo);
                } else {
                    System.out.println( "Seu saldo R$ " + saldo + " Voce nao tem saldo suficiente, recarregue seu bilhete!!!");
                } 
            } if ( opcao == 4 ) {
                System.out.println("Seu saldo atual: R$ " + saldo);
                System.out.println("\nQuanto gostaria de transferir para outro bilhete?"); 
                valorTransferir = entrada.nextDouble();
                if (saldo >= valorTransferir) {
                    saldo -= valorTransferir;
                    saldo1 += valorTransferir;
                    System.out.println("Transferencia realizada com sucesso!!!");
                    System.out.printf("Seu novo saldo: R$ %.2f%n", saldo);
                    System.out.printf("Saldo do outro bilhete: R$ %.2f%n", saldo1); 
                } else {System.out.println("Voce nao tem creditos para transferir para o outro bilhete");}
            }
            
        } while (continuar);
    }
}