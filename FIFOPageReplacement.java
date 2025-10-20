import java.util.LinkedList;
import java.util.Queue;

public class FIFOPageReplacement {
    public static void main(String[] args) {
        int n = 12;
        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};
        int capacity = 3;

        System.out.println("Page reference string: 1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5");
        System.out.println("Number of frames: " + capacity);

        Queue<Integer> frame = new LinkedList<>();
        int pageFaults = 0;
        for (int page : pages) {
            if (!frame.contains(page)) {
                pageFaults++;
                if (frame.size() == capacity) {
                    frame.poll();
                }
                frame.add(page);
            }
        }

        System.out.println("\nTotal page faults: " + pageFaults);
    }
}