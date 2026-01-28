/*import java.lang.System;
import java.util.Scanner;
public class task1{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int age = scanner.nextInt();
        System.out.println("My name is " + name);
        System.out.print("My age is " +age);
    }
}

import java.lang.System;
import java.util.Scanner;
public class task1{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character after nextInt()
        String address = scanner.nextLine();// Add the address input
        System.out.println("My name is " + name);
        System.out.println("My age is " +age);
        System.out.print("My address is " +address);;
    }
}


import java.lang.System;
import java.util.Scanner;
public class task1 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c= scanner.nextInt();
        int d = a*b*c;
        int e = a+b+c;
        System.out.print(d/e);
        scanner.close();
    }
}*/

import java.lang.System;
import java.util.Scanner;

public class task1{
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        double score = scanner.nextDouble();
        scanner.nextLine();
        String Dept = scanner.nextLine();
        System.out.println("My name is " + name);
        System.out.println("My score is " + score/10);
        System.out.println("My department is " + Dept);
        scanner.close();
    }
}