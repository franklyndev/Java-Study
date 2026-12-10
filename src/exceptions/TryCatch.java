package exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {
    // Trata o erro e faz o código continuar mesmo se der exception
    public static void main(String[] args) {

        method1();

        System.out.println("End of program");
    }

    public static void method1() {
        System.out.println("****METHOD1 START****");
        method2();
        System.out.println("****METHOD1 END****");
    }

    public static void method2() {
        System.out.println("****METHOD2 START****");
        Scanner sc = new Scanner(System.in);
        try {
            String[] vet = sc.nextLine().split(" ");
            int position = sc.nextInt();
            System.out.println(vet[position]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid position");
            e.printStackTrace(); // Mostra o caminho até chegar no erro
            sc.next();
        }
        catch (InputMismatchException e) {
            System.out.println("Input error");
        }
        System.out.println("****METHOD2 END****");
    }

}
