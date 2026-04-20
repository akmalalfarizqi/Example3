/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.example3;

/**
 *
 * @author Akmal Alfarizqi
 */
import java.util.Scanner;
public class Example3 {

    public static void main(String[] args) {
        int value1;
        System.out.println("Start the program");
        Scanner input = new Scanner(System.in);
        System.out.print("Input value  : ");
        value1 = input.nextInt();
        if (value1 > 0)
            System.out.println("Positive number");
        else if (value1 < 0)
            System.out.println("Negative number");
        else
            System.out.println("Zero number");
        System.out.println("Program finished");
    }
}
