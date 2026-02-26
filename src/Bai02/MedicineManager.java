package Bai02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


public class MedicineManager {
    public static void main(String[] args) {
        ArrayList<String> medicines = new ArrayList<>(Arrays.asList("Paracetamol", "Ibuprofen", "Panadol", "Paracetamol", "Aspirin", "Ibuprofen"));

        ArrayList<String> ketQua = new ArrayList<>();

        for (String thuoc : medicines) {
            if (!ketQua.contains(thuoc)) {
                ketQua.add(thuoc);
            }
        }

        Collections.sort(ketQua);
        System.out.println(ketQua);

    }
}
