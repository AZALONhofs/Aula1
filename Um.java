import java.util.Scanner;
public class Um{ 
  public static void main(String [] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Insira a sua idade: ");
    int idade = scanner.nextInt();
    scanner.nextLine();
    System.out.println("Agora o nome: ");
    String nome = scanner.nextLine();
    System.out.println("Insira seu cpf");
    String cpf = scanner.nextLine();
    scanner.close();
    System.out.println("sua idade é:" + idade + "Seu nome é:" + nome + "Seu CPF é " + cpf);  
  }
}
