package Vyuka.OOP.adts;

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            int randomNumber = (int) (Math.random() * 151);
            while (numbers.contains(randomNumber)){
                randomNumber = (int) (Math.random() * 151);
            }
            numbers.add(randomNumber);
        }
        Collections.sort(numbers);
        System.out.println(numbers);


        Set<Integer> uniqueNumbers = new HashSet<>();
        while (uniqueNumbers.size() < 100){
            uniqueNumbers.add((int) (Math.random() * 151));
        }
        System.out.println(uniqueNumbers);

        List<Integer> uniqueList = new ArrayList<>(uniqueNumbers);
        for (Integer num : uniqueList){
            System.out.println(num);
        }
    }
}
