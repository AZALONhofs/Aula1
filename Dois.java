import java.util.Scanner;
public class Dois{
  public static void main(String [] args) {
   Scanner scanner = new Scanner(System.in);
   System.out.println("Insira o primeiro número: ");
   double num1 = scanner.nextDouble();
   scanner.nextLine();
   System.out.println("Insira o segundo: ");
   double num2 = scanner.nextDouble();
   double soma = (num1 + num2);
   double multi = (num1 * num2);
   double div = (num1 / num2);
   double sub = (num1 - num2);
   System.out.println("Informe o que vc quer - 1=Adicao\n 2=Subtracao\n 3=multiplicacao\n 4= divisao");
   int select = scanner.nextInt();
   scanner.close();
      if (select == 1) {
        System.out.println("soma = " + soma);
      } else if(select == 2) {
	  System.out.println("sub = " + sub);
        } else if(select == 3) {
            System.out.println("multi = " + multi);
          } else if(select == 4) {
              System.out.println("div = " + div);
             }
    }
}