public class FirstFit {
    public static void main(String[] args) {
        int m = 5;
        int[] memoryBlocks = {100, 500, 200, 300, 600};
        int n = 4;
        int[] processSizes = {212, 417, 112, 426};

        System.out.println("Memory blocks: 100, 500, 200, 300, 600");
        System.out.println("Processes: 212, 417, 112, 426");

        int[] allocation = new int[n];
        for (int i = 0; i < n; i++) {
            allocation[i] = -1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (memoryBlocks[j] >= processSizes[i]) {
                    allocation[i] = j;
                    memoryBlocks[j] -= processSizes[i];
                    break;
                }
            }
        }

        System.out.println("\nProcess No.\tProcess Size\tBlock No.");
        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + "\t\t" + processSizes[i] + "\t\t");
            if (allocation[i] != -1) {
                System.out.print(allocation[i] + 1);
            } else {
                System.out.print("Not Allocated");
            }
            System.out.println();
        }
    }
}