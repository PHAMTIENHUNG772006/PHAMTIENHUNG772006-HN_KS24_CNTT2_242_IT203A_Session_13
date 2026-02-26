package Bai04;
import java.util.LinkedList;

public class EmergencyRoom {
    private LinkedList<String> patients;

    public EmergencyRoom() {
        patients = new LinkedList<>();
    }

    public void patientCheckIn(String name) {
        patients.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        patients.addFirst(name);
    }

    public void treatPatient() {
        if (patients.isEmpty()) {
            System.out.println("Không còn bệnh nhân trong danh sách.");
        } else {
            String current = patients.pollFirst();
            if (current != null) {
                if (patients.isEmpty()) {
                    System.out.println("Đang khám: " + current);
                } else {
                    System.out.println("Đang cấp cứu: " + current);
                }
            }
        }
    }


}