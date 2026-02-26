package Bai03;

import java.util.ArrayList;
import java.util.Arrays;

public class Bai03 {
    public static void main(String[] args) {
        ArrayList<Integer> integer1 = new ArrayList<>(Arrays.asList(101,102,105));

        ArrayList<Integer> integer2 = new ArrayList<>(Arrays.asList(101,108,105));

       ArrayList<Integer> integerResult = new ArrayList<>();


        for (int i = 0; i < integer1.size(); i++) {
            for (int j = 0; j < integer2.size(); j++) {
                if (integer1.get(i) == integer2.get(j)){
                    integerResult.add(integer1.get(i));
                }
            }
        }

        System.out.println(Arrays.toString(integerResult.toArray()));


        ArrayList<String> string1 = new ArrayList<>(Arrays.asList("DN01", "DN02", "DN03"));

        ArrayList<String> string2 = new ArrayList<>(Arrays.asList("DN02", "DN04"));

        ArrayList<String> stringResult = new ArrayList<>();



        for (int i = 0; i < string1.size(); i++) {
            for (int j = 0; j < string2.size(); j++) {
                if (string1.get(i) == string2.get(j)){
                    stringResult.add(string1.get(i));
                }
            }
        }

        System.out.println(Arrays.toString(stringResult.toArray()));

    }
}
