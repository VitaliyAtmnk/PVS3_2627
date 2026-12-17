package oop.adts;

import java.util.*;

public class SetDemo {

    public static void main(String[] args) {
//        //vygeneruj 100 nahodnych cisel(0-150), at jsou unikatni
//        ArrayList<Integer> numbers = new ArrayList<>();
//        //naivne....
//        for (int i = 0; i < 100; i++) {
//            numbers.add((int) (Math.random() * 151));
//        }
//        Collections.sort(numbers);
//        System.out.println(numbers);
//        numbers.clear();
//
//        //trochu lepe...
//        for (int i = 0; i < 100; i++) {
//            int randomNumber = (int) (Math.random() * 151);
//            while (numbers.contains(randomNumber)) {
//                randomNumber = (int) (Math.random() * 151);
//            }
//        }
//        Collections.sort(numbers);
//        System.out.println(numbers);
//        System.out.println(numbers.size());
//        numbers.clear();
//
        Set<Integer> uniqueNumbers = new HashSet<>();
        uniqueNumbers.add(5);
        System.out.println(uniqueNumbers);
        uniqueNumbers.add(5);
        uniqueNumbers.add(3);
        System.out.println(uniqueNumbers);
        System.out.println("size: " + uniqueNumbers.size());
        uniqueNumbers.clear();

        while (uniqueNumbers.size() < 100){
            uniqueNumbers.add((int)(Math.random()*151));
        }
        System.out.println(uniqueNumbers);
        List<Integer> uniqueList = new ArrayList<>(uniqueNumbers);
        //s timhle se da jiz pracovat dale....zejm. get()
        for (Integer num : uniqueList){
            System.out.println(num);
        }
    }
}
