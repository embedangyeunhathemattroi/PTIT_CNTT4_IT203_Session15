
package B2;

public class Main {
    public static void main(String[] args) {

        PatientQueue queue = new PatientQueue();

        queue.addPatient(new Patient("BN01", "Nguyễn Văn A", 30));
        queue.addPatient(new Patient("BN02", "Trần Thị B", 25));
        queue.addPatient(new Patient("BN03", "Lê Văn C", 40));

        queue.displayQueue();

        System.out.println("\nBệnh nhân tiếp theo: " + queue.peekNextPatient());

        System.out.println("\nGọi bệnh nhân...");
        queue.callNextPatient();

        queue.displayQueue();
    }
}