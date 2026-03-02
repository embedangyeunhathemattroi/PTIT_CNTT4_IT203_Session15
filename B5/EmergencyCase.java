package B5;

import java.util.Stack;

public class EmergencyCase {

    private Patient patient;
    private Stack<TreatmentStep> steps;

    public EmergencyCase(Patient patient) {
        this.patient = patient;
        this.steps = new Stack<>();
    }

    public Patient getPatient() {
        return patient;
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("Them buoc: " + step);
    }

    public TreatmentStep undoStep() {
        if (steps.isEmpty()) {
            System.out.println("Khong co buoc nao đe Undo.");
            return null;
        }
        TreatmentStep removed = steps.pop();
        System.out.println("Đa Undo: " + removed);
        return removed;
    }

    public void displaySteps() {
        if (steps.isEmpty()) {
            System.out.println("Chưa có bước xử lý.");
            return;
        }

        System.out.println("Cac buoc xu ly " + patient.getName());
        for (int i = steps.size() - 1; i >= 0; i--) {
            System.out.println(steps.get(i));
        }
    }
}