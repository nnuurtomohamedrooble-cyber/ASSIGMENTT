import java.util.LinkedList;
import java.util.Queue;
public class ClinicQueue {
    public static void main(String[] args) {
        Queue<String> patients = new LinkedList<>();

        patients.add("Farah");
        patients.add("Sahra");

        // The doctor sees 3 patients
        for (int i = 1; i <= 3; i++) {
            if (!patients.isEmpty()) {
                System.out.println("Doctor sees: " + patients.remove());
            } else {
                System.out.println("No patients waiting.");
            }
        }

        // Safe methods on an empty queue
        System.out.println("peek(): " + patients.peek());
        System.out.println("poll(): " + patients.poll());
    }
}