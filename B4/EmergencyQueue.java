package B4;

import java.util.PriorityQueue;
import java.util.Comparator;

public class EmergencyQueue {

    private PriorityQueue<EmergencyPatient> queue;
    private int counter = 0;

    public EmergencyQueue() {

        queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {

                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }

                return p1.getArrivalOrder() - p2.getArrivalOrder();
            }
        });
    }

    public void addPatient(EmergencyPatient p) {
        p.setArrivalOrder(counter++);
        queue.offer(p);
        System.out.println("Đa tiep nhan: " + p);
    }

    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Khong con benh nhan.");
            return null;
        }
        EmergencyPatient p = queue.poll();
        System.out.println("Đang kham: " + p);
        return p;
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}