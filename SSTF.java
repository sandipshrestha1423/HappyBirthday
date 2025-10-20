import java.util.ArrayList;

public class SSTF {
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

        System.out.println("Disk requests: 98, 183, 37, 122, 14, 124, 65, 67");
        System.out.println("Initial head position: " + head);

        int totalSeekTime = 0;
        while (!requests.isEmpty()) {
            int shortestDistance = Integer.MAX_VALUE;
            int nextRequest = -1;
            int nextRequestIndex = -1;

            for (int i = 0; i < requests.size(); i++) {
                int distance = Math.abs(head - requests.get(i));
                if (distance < shortestDistance) {
                    shortestDistance = distance;
                    nextRequest = requests.get(i);
                    nextRequestIndex = i;
                }
            }
            totalSeekTime += shortestDistance;
            head = nextRequest;
            requests.remove(nextRequestIndex);
        }

        System.out.println("\nTotal seek time: " + totalSeekTime);
    }
}