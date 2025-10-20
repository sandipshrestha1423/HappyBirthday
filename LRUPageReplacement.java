import java.util.ArrayList;

public class LRUPageReplacement {
    public static void main(String[] args) {
        int n = 12;
        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};
        int capacity = 3;

        System.out.println("Page reference string: 1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5");
        System.out.println("Number of frames: " + capacity);

        ArrayList<Integer> frame = new ArrayList<>();
        int pageFaults = 0;
        for (int page : pages) {
            if (!frame.contains(page)) {
                pageFaults++;
                if (frame.size() == capacity) {
                    frame.remove(0);
                }
                frame.add(page);
            } else {
                frame.remove((Integer) page);
                frame.add(page);
            }
        }

        System.out.println("\nTotal page faults: " + pageFaults);
    }
}