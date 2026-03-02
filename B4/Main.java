package B4;

public class Main {
    public static void main(String[] args) {

        EmergencyQueue queue = new EmergencyQueue();

        queue.addPatient(new EmergencyPatient("BN01", "Nguyễn A", 2));
        queue.addPatient(new EmergencyPatient("BN02", "Trần B", 1));
        queue.addPatient(new EmergencyPatient("BN03", "Lê C", 2));
        queue.addPatient(new EmergencyPatient("BN04", "Phạm D", 1));

        System.out.println("\nGọi khám lần 1:");
        queue.callNextPatient();

        System.out.println("\nGọi khám lần 2:");
        queue.callNextPatient();
    }
}