package com.school.basics;

public class Execise08 {
    static void main(String[]args){
        // Widening
        int myInt = 100;
        double myDouble = myInt;

        // Narrowing
        double price = 9.99;
        int wholePrice = (int) price;

        // char to int
        char letter = 'Z';
        int asciiValue = letter;

        System.out.println("int value: " + myInt +  " → " + "double value: " + myDouble);
        System.out.println("double value: " + price + " → " + "int value: " + wholePrice);
        System.out.println("char value: " + letter + " → " + "ASCII value: " + asciiValue);
    }
}
