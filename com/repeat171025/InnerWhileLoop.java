package com.com.repeat171025;

public class InnerWhileLoop
{
    static void main(String[] args)
    {
        int i =1;

        while(i<=5){
            System.out.println("Hai "+i);
            i++;
            int j =1;
            while(j<=2){
                System.out.println("Hello "+j);
                j++;
            }
        }
    }
}
