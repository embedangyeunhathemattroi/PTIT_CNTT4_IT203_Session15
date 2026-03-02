package B5;

public class Main {

    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        Patient p1 = new Patient("BN01", "Nguyễn Văn A", 35);
        Patient p2 = new Patient("BN02", "Trần Thị B", 28);


        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);


        queue.addCase(case1);
        queue.addCase(case2);
        EmergencyCase currentCase = queue.getNextCase();

        if (currentCase != null) {

            currentCase.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "20:00"));
            currentCase.addStep(new TreatmentStep("Đo huyết áp", "20:05"));
            currentCase.addStep(new TreatmentStep("Chẩn đoán sơ bộ", "20:10"));

            System.out.println();
            currentCase.displaySteps();

            System.out.println("\nUndo bước gần nhất...");
            currentCase.undoStep();

            System.out.println();
            currentCase.displaySteps();
        }
    }
}