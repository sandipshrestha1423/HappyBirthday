import java.util.ArrayList;
import java.util.Collections;

public class SCAN {
    public static void main(String[] args) {
        int n = 8;
        ArrayList<Integer> requests = new ArrayList<>();
        requests.add(98);
        requests.add(183);
        requests.add(37);
        requests.add(122);
        requests.add(14);
        requests.add(124);
        requests.add(65);
        requests.add(67);
        int head = 53;
        int diskSize = 200;
        String direction = "right";

        System.out.println("Disk requests: 98, 183, 37, 122, 14, 124, 65, 67");
        System.out.println("Initial head position: " + head);
        System.out.println("Disk size: " + diskSize);
        System.out.println("Direction: " + direction);

        int totalSeekTime = 0;
        Collections.sort(requests);

        if (direction.equals("right")) {
            for (int i = 0; i < requests.size(); i++) {
                if (requests.get(i) >= head) {
                    totalSeekTime += Math.abs(head - requests.get(i));
                    head = requests.get(i);
                }
            }
            totalSeekTime += Math.abs(head - (diskSize - 1));
            head = diskSize - 1;
            for (int i = requests.size() - 1; i >= 0; i--) {
                if (requests.get(i) < head) {
                    totalSeekTime += Math.abs(head - requests.get(i));
                    head = requests.get(i);
                }
            }
        } else { // left
            for (int i = requests.size() - 1; i >= 0; i--) {
                if (requests.get(i) <= head) {
                    totalSeekTime += Math.abs(head - requests.get(i));
                    head = requests.get(i);
                }
            }
            totalSeekTime += Math.abs(head - 0);
            head = 0;
            for (int i = 0; i < requests.size(); i++) {
                if (requests.get(i) > head) {
                    totalSeekTime += Math.abs(head - requests.get(i));
                    head = requests.get(i);
                }
            }
        }

        System.out.println("\nTotal seek time: " + totalSeekTime);
    }
}