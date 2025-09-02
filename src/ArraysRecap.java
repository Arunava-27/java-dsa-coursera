import java.util.*;

public class ArraysRecap {
    public static void main(String[] args){
        int[] arr = {5, 7, 10, 1, 25};

        //get
        System.out.println(arr[2]);

        //set
        arr[2] = 30;
        System.out.println(arr[2]);

        //length
        System.out.println(arr.length);

        //traverse array
        //noinspection ForLoopReplaceableByForEach
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

        // last element
        System.out.print("last element : ");
        System.out.println(arr[arr.length-1]);
    }
}
