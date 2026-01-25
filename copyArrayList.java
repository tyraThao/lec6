package lec6_arraysList;

import java.util.ArrayList;

public class copyArrayList {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");

        ArrayList<String> copiedFruits = new ArrayList<>(fruits);
        System.out.println("Original fruits list:");
        System.out.println(fruits);

        System.out.println("Copied fruits list:");
        System.out.println(copiedFruits);
    }
}
