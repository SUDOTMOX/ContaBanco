
import java.util.Scanner;



public class Main {
    
    public static void main(String[] args) {
     contaTerminal conta1 = new contaTerminal();
     
     System.err.println("Digite o número da agencia: ");
     Scanner sc = new Scanner(System.in);
      
     conta1.agencia = sc.nextLine();
        System.err.println("Digite o número da conta: ");
        conta1.numero = sc.nextInt();
        sc.nextLine();
       
        System.err.println("Digite o nome do cliente: ");
        conta1.nomeCliente = sc.nextLine();
       
        System.err.println("Digite o saldo da conta: ");
        conta1.saldo = sc.nextDouble();
        sc.nextLine();
       
        conta1.exibirDados();
        

     
    }
}