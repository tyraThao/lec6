package lec6_arraysList;

import java.util.*;
import java.util.ArrayList;

public class removenumber {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            numbers.add(rand.nextInt(100) + 1);
        }
        System.out.println("Original list:");
        System.out.println(numbers);
        numbers.remove(3);
        System.out.println("Updated list after removing index 3:");
        System.out.println(numbers);
    }
}
