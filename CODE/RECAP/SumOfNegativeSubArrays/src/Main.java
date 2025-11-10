import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

/*
Problem:
Given an array of integers, count the number of contiguous subarrays that have a negative sum.
example:
Input:
5
1 -2 4 -5 1 3

Output:
9
 */
        int count = 0;
        Scanner sc = new Scanner(System.in);
        String[] stringArray = sc.nextLine().split(" ");
        int [] intArray = new int[stringArray.length];

        //turn string values into int
        for(int i = 0;i< stringArray.length;i++) {
            try {
                intArray[i] = Integer.parseInt(stringArray[i]);
            }
            catch (NumberFormatException e) {
                System.out.println("Skipping invalid input: "+ stringArray[i]);
                intArray[i] = 0;
            }
        }

        // calculate the total negative subarrays
        for(int left = 0;left< intArray.length;left++) {
            int summ = 0;

            for (int right = left;right< intArray.length;right++) {
                summ += intArray[right];

                if (summ < 0) {
                    count ++;
                }
            }
        }

        //print out count
        System.out.println(count);


        sc.close();
    }
}
