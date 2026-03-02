package B3;

import java.util.Stack;

public class MedicationProcessChecker {

    private Stack<String> stack;

    public MedicationProcessChecker() {
        stack = new Stack<>();
    }

    public boolean checkProcess(String[] actions) {

        reset();
        for (int i = 0; i < actions.length; i++) {

            String action = actions[i];

            if (action.equals("PUSH")) {
                stack.push("Medication");
                System.out.println("Bước " + (i + 1) + ": PUSH → Phát thuốc");
            }

            else if (action.equals("POP")) {

                if (stack.isEmpty()) {
                    System.out.println(" Lỗi tại bước " + (i + 1) +
                            ": POP khi chưa phát thuốc (Stack rỗng)");
                    return false;
                }

                stack.pop();
                System.out.println("Bước " + (i + 1) + ": POP → Hoàn tất phát thuốc");
            }

            else {
                System.out.println(" Lỗi: Hành động không hợp lệ tại bước " + (i + 1));
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println(" Kết thúc ca trực nhưng vẫn còn thuốc chưa hoàn tất.");
            return false;
        }

        System.out.println(" Quy trình hợp lệ.");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}