package Bai01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class FilterPatient {
    public static void main(String[] args) {
        ArrayList<Double> input = new ArrayList<>(
                Arrays.asList(36.5, 40.2, 37.0, 12.5, 39.8, 99.9, 36.8)
        );

        Iterator<Double> iterator = input.iterator();
        double sum = 0;

        while (iterator.hasNext()) {
            double element = iterator.next();

            if (element < 34.0 || element > 42.0) {
                iterator.remove();
            }
        }

        for (int i = 0; i < input.size(); i++) {
            sum += input.get(i);
        }

        double avg = sum / input.size();

        System.out.printf("Nhiệt độ trung bình là : %.2f", avg);
    }
}