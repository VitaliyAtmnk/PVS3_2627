package vyuka.basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class ArrayExamples {
    public static void main(String[] args) {
        int[] arr = {1,4,8,3,2,4,9,2,6};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        double avg = 0;
        for (int i = 0; i < arr.length; i++) {
            if(min > arr[i]) min = arr[i];
            if(max < arr[i]) max = arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            avg += arr[i];
        }
        avg /= arr.length;
        System.out.println("Unsorted: " + Arrays.toString(arr));
        System.out.println("Min: " + min + " Max: " + max);
        System.out.println("Průměr: " + avg);
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0) arrayList.add(arr[i]);
        }
        System.out.print("Can be devided by 2: ");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.print(arrayList.get(i) + " ");
        }
        System.out.println();

        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(2);
        hashSet.add(2);
        hashSet.add(6);
        hashSet.add(7);
        hashSet.add(2);
        hashSet.add(2);
        hashSet.add(8);
        hashSet.add(9);
        hashSet.add(12);
        System.out.println("HashSet: " + Arrays.toString(hashSet.toArray()));
    }
}
