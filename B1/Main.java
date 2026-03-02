package B1;

public class Main {
    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật huyết áp", "02/03/2026 19:00"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm máu", "02/03/2026 19:10"));
        history.addEdit(new EditAction("Chỉnh sửa đơn thuốc", "02/03/2026 19:20"));

        history.displayHistory();

        System.out.println("\nChỉnh sửa gần nhất: " + history.getLatestEdit());

        System.out.println("\nThực hiện Undo...");
        history.undoEdit();

        history.displayHistory();
    }
}