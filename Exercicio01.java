// Nome: Davi Fernandes Alves
// Matrícula: 1261946667

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       
 Scanner scanner = new Scanner(System.in);

 System.out.println("Digite um número: ");
 int numero = scanner.nextInt();

 if (numero % 2 == 0) {
    System.out.println(numero + " é par");
 }else
    System.out.println(numero + " é impar");
    }
}
