package lec6_arraysList;

import java.util.ArrayList;

public class removeduplicate {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("An");
        names.add("Binh");
        names.add("Chi");
        names.add("An");
        names.add("Dung");
        names.add("Binh");
        for (int i = 0; i < names.size(); i++) {
            for (int j = i + 1; j < names.size(); j++) {
                if (names.get(i).equals(names.get(j))) {
                    names.remove(j);
                    j--;
                }
            }
        }
        System.out.println("List after removing duplicates:");
        System.out.println(names);
    }
}
