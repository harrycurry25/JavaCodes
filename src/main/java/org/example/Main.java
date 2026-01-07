package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Calculator add=(a,b)-> a+b;
        System.out.println("Addition "+ add.calculate(5,3));


        Calculator sub=(int a,int b)->a-b;
        System.out.println("Subtraction "+ sub.calculate(10,5));

        Calculator multiply=(int a,int b)->
        {
            int result= a*b;
            return result;
        };

        System.out.println("Multiplication "+ multiply.calculate(10,5));
    }
}