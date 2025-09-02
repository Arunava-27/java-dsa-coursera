//write an algorithm to find sum of all elements in an array of size n

import java.util.Scanner;

public class SumOfArrayElements {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter one element at each line");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        // sum logic
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        System.out.println("Sum of array of elements : "+sum);
    }
}
