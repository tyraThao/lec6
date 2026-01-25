package lec6_arraysList;

import java.util.ArrayList;

public class addnumber {

    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            num.add(i);
        }
        System.out.println("Elements in the ArrayList: " + num);

    }

}
