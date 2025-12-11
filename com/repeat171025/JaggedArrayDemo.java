package com.com.repeat171025;

public class JaggedArrayDemo
{
    static void main(String[] args)
    {
        int[][] number = new int[3][];
        number[0] = new int[4];
        number[1] = new int[2];
        number[2] = new int[5];

        for (int i=0;i<number.length;i++){
            for (int j=0;j<number[i].length;j++){
                number[i][j] = (int) (Math.random() * 10);
            }
        }

        for(int[] num: number){
            for (int m : num){
                System.out.print(m+" ");
            }
            System.out.println();
        }
    }
}
