
package javaall;

import java.util.Scanner;

public class UserInput2 {
    public static void main(String[] args) {
        int num; 

        Scanner input = new Scanner(System.in);

        System.out.print("Number is: "); // Input prompt
        num = input.nextInt();

        System.out.print("Number = " + num);
    }
}
