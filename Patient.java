public class Patient implements Comparable<Patient> {
    private String name;
    private int priority;
    private int arrivalOrder;

    public Patient(String name, int priority, int order) {
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = order;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getArrivalOrder() {
        return arrivalOrder;
    }

    public void setArrivalOrder(int arrivalOrder) {
        this.arrivalOrder = arrivalOrder;
    }

    @Override
    public int compareTo(Patient p) {
        if (this.priority > p.priority) {
            return 1;
        } else if (this.priority < p.priority) {
            return -1;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return name + " (P=" + priority + " and #" + arrivalOrder + ")";
    }
}
