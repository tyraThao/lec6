package lec6_arraysList;

import java.util.ArrayList;

public class IterateArrayList {

    public static void main(String[] args) {
        ArrayList<Double> dou = new ArrayList<>();
        dou.add(2.3);
        dou.add(3.7);
        dou.add(5.6);
        dou.add(12.45);
        dou.add(9.8);
        System.out.println("cac so kep: ");
        for (int i = 0; i < dou.size(); i++) {
            System.out.println(dou.get(i));

        }

    }

}
