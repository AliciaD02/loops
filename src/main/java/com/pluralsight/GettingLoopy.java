package com.pluralsight;

public class GettingLoopy {
    public static void main(String[] args) {//always start with main method
        //while loop
        for(int i = 0; i <=10 ; i++) {
            System.out.println(i);

        }

        System.out.println("\n\ncontinue/break with for:");
           // start a sum or running number
     int sum = 0;
        for(int k = 1; k<10; k ++){
            if(k % 3== 0){

                break;
            }
                sum += k;
            // print ouyt the sum
            System.out.println("Sum: " + sum);

        }



    }
}
