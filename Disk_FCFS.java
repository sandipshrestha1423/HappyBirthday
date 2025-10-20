public class Disk_FCFS {
    public static void main(String[] args) {
        int n = 8;
        int[] requests = {98, 183, 37, 122, 14, 124, 65, 67};
        int head = 53;

        System.out.println("Disk requests: 98, 183, 37, 122, 14, 124, 65, 67");
        System.out.println("Initial head position: " + head);

        int totalSeekTime = 0;
        for (int i = 0; i < n; i++) {
            totalSeekTime += Math.abs(head - requests[i]);
            head = requests[i];
        }

        System.out.println("\nTotal seek time: " + totalSeekTime);
    }
}