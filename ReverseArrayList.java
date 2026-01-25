package lec6_arraysList;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Original list:");
        System.out.println(numbers);

        Collections.reverse(numbers);

        System.out.println("Reversed list:");
        System.out.println(numbers);
    }
}
