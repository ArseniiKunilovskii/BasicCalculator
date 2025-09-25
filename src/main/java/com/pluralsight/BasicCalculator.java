package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        float firstNumber;
        float secondNumber;

        //Greetings and instruction
        System.out.println("Hello User! You opened a calculator.");
        System.out.println("This program will perform multiplication for you.");
        System.out.println("Please input a first number click enter and input your second number.");
        System.out.println();
        System.out.println("Your first number is: ");
        firstNumber = in.nextFloat();
        System.out.println("Your second number is: ");
        secondNumber = in.nextFloat();
        System.out.println("Your output is: " + firstNumber*secondNumber);
    }
}
