package B3;

public class Main {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();
        System.out.println("Kiểm tra ca trực 1 ");
        String[] ca1 = { "PUSH", "PUSH", "POP", "POP" };
        checker.checkProcess(ca1);

        System.out.println("\n Kiểm tra ca trực 2 ");
        String[] ca2 = { "PUSH", "POP", "POP" };
        checker.checkProcess(ca2);

        System.out.println("\n Kiểm tra ca trực 3 ");
        String[] ca3 = { "PUSH", "PUSH", "POP" };
        checker.checkProcess(ca3);
    }
}