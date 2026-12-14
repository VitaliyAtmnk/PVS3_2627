package Vyuka.OOP.adts.generics;

public class Basics {
    static <T> void printArray(T[] arr){
        for (T prvek : arr){
            System.out.println(prvek.toString());
        }
    }

    static <E> E lastElement(E[] arr){
        return arr[arr.length - 1];
    }

    static <M extends Comparable<M>> M maxElement(M[] arr){
        M max = arr[0];

        for (M prvek : arr){
            if (max.compareTo(prvek) < 0){
                max = prvek;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3};
        String[] strArr = {"Hello", "Generics", "Random"};

        printArray(arr);
        printArray(strArr);

        System.out.println(lastElement(arr));
        System.out.println(maxElement(arr));
    }
}
