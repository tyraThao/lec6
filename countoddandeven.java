package lec6_arraysList;

import java.util.*;
import java.util.ArrayList;

public class countoddandeven {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 15; i++) {
            numbers.add(rand.nextInt(50) + 1);
        }

        System.out.println("Generated numbers:");
        System.out.println(numbers);
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < numbers.size(); i++) {
            int num = numbers.get(i);
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even numbers: " + evenCount);
        System.out.println("Odd numbers: " + oddCount);
    }
}
