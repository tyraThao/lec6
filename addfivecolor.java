package lec6_arraysList;

import java.util.ArrayList;

public class addfivecolor {

    public static void main(String[] args) {
        ArrayList<String> color = new ArrayList<>();
        color.add("Red");
        color.add("Blue");
        color.add("Yellow");
        color.add("Black");
        color.add("White");
        color.set(1, "Yellow");
        System.out.println("Updated color list:");
        for (String colors : color) {
            System.out.println(colors);

        }
    }
}
