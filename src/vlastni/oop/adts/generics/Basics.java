package vlastni.oop.adts.generics;

public class Basics {
    static <T> void printArray(T[] arr){
        for (T prvek : arr){
            System.out.println(prvek.toString());
        }
    }
    static <E> E printLast(E[] arr){
        return arr[arr.length-1];
    }
    static <T extends Comparable<T>> T maxElement(T[] arr){
        T curr = arr[0];
        for (T elem : arr){
            if (elem.compareTo(curr)>0) {
                curr = elem;
            }
        }
        return curr;
    }

    public static void main(String[] args) {
        Integer[]ints = {1,2,3,4,5,6,7,8,9,8}; //nejde pro primitivní typy (int, double, char atd.)
        String[] strArr = {"ahoj,","jak","se","máš?"};
        Basics.printArray(ints);
        Basics.printArray(strArr);
        System.out.println(Basics.maxElement(strArr));

    }
}
