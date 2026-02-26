package Bai04;

public class Bai04 {
    public static void main(String[] args) {
        EmergencyRoom doctor = new EmergencyRoom();

        doctor.patientCheckIn("A");
        doctor.patientCheckIn("B");
        doctor.emergencyCheckIn("C");

        doctor.treatPatient();
        doctor.treatPatient();
        doctor.treatPatient();
    }
}
