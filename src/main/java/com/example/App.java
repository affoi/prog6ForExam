package com.example;

public class App 
{
    public static void main( String[] args )
    {
        int a = 5;
        int b = 2;
        App app = new App();
        int result = app.add(a, b);
        System.out.println("Sum of " + a + "and " + " b :" + result);
    }
    public int add(int x, int y){
        return x+y;
    }
}
