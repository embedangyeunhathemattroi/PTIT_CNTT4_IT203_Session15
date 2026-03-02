package B4;

public class EmergencyPatient {

    private String id;
    private String name;
    private int priority;
    private int arrivalOrder;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getArrivalOrder() {
        return arrivalOrder;
    }

    public void setArrivalOrder(int arrivalOrder) {
        this.arrivalOrder = arrivalOrder;
    }

    @Override
    public String toString() {
        String level = (priority == 1) ? "Cap Cuu" : "Thuong";
        return "ID: " + id + " | " + name + " | " + level;
    }
}
