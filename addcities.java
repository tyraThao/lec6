package lec6_arraysList;

import java.util.ArrayList;

public class addcities {

    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("New York");
        cities.add("London");
        cities.add("Da Nang");
        cities.add("Da Lat");
        cities.add("Tokyo");
        if (cities.contains("London")) {
            System.out.println("London have the list city");
        } else {
            System.out.println("London have not the list city");
        }
    }
}
