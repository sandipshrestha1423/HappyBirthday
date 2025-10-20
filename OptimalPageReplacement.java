import java.util.ArrayList;

public class OptimalPageReplacement {
    public static void main(String[] args) {
        int n = 12;
        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};
        int capacity = 3;

        System.out.println("Page reference string: 1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5");
        System.out.println("Number of frames: " + capacity);

        ArrayList<Integer> frame = new ArrayList<>();
        int pageFaults = 0;
        for (int i = 0; i < n; i++) {
            if (!frame.contains(pages[i])) {
                pageFaults++;
                if (frame.size() < capacity) {
                    frame.add(pages[i]);
                } else {
                    int farthest = -1;
                    int replaceIndex = -1;
                    for (int j = 0; j < frame.size(); j++) {
                        int nextUse = Integer.MAX_VALUE;
                        for (int k = i + 1; k < n; k++) {
                            if (frame.get(j) == pages[k]) {
                                nextUse = k;
                                break;
                            }
                        }
                        if (nextUse > farthest) {
                            farthest = nextUse;
                            replaceIndex = j;
                        }
                    }
                    frame.set(replaceIndex, pages[i]);
                }
            }
        }

        System.out.println("\nTotal page faults: " + pageFaults);
    }
}