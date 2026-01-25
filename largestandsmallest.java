package lec6_arraysList;

import java.util.ArrayList;

public class largestandsmallest {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(12);
        numbers.add(45);
        numbers.add(7);
        numbers.add(89);
        numbers.add(23);

        int largest = numbers.get(0);
        int smallest = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) > largest) {
                largest = numbers.get(i);
            }
            if (numbers.get(i) < smallest) {
                smallest = numbers.get(i);
            }
        }

        System.out.println("Numbers list: " + numbers);
        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);
    }
}
