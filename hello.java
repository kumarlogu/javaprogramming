/*class main {
    public static void main (String[] args) {
        System.out.println("Vanakam da mapla");
    }
}*/

/*Add Two numbers
class add{
    public static void main(String[] args){
        System.out.println("Addition of Two number");
        int num1 = 10;
        int num2 = 10;
        int add = num1 + num2;
        System.out.println("The Addition of two numbers are "+ add);
    }
}*/


///User input with addition of two numbers
import java.lang.System;
import java.util.Scanner;
public class hello{
    public static void main(String[] args){
        System.out.println("Addition of two number with user input");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = scanner.nextInt();
        System.out.println("Addition of two number is:" +num1);
    }
}
