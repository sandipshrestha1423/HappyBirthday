public class SJF {
    public static void main(String[] args) {
        int n = 4;
        int[] burstTime = {6, 8, 7, 3};
        int[] processId = {1, 2, 3, 4};

        System.out.println("Processes and their burst times:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + processId[i] + ": Burst Time = " + burstTime[i]);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (burstTime[j] > burstTime[j + 1]) {
                    int tempBurst = burstTime[j];
                    burstTime[j] = burstTime[j + 1];
                    burstTime[j + 1] = tempBurst;

                    int tempProcess = processId[j];
                    processId[j] = processId[j + 1];
                    processId[j + 1] = tempProcess;
                }
            }
        }

        findAverageTime(n, burstTime, processId);
    }

    static void findAverageTime(int n, int[] burstTime, int[] processId) {
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        waitingTime[0] = 0;
        turnaroundTime[0] = burstTime[0];

        for (int i = 1; i < n; i++) {
            waitingTime[i] = waitingTime[i - 1] + burstTime[i - 1];
            turnaroundTime[i] = waitingTime[i] + burstTime[i];
        }

        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");
        for (int i = 0; i < n; i++) {
            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];
            System.out.println(processId[i] + "\t\t" + burstTime[i] + "\t\t" + waitingTime[i] + "\t\t" + turnaroundTime[i]);
        }
        System.out.println("\nAverage Waiting Time: " + (float) totalWaitingTime / n);
        System.out.println("Average Turnaround Time: " + (float) totalTurnaroundTime / n);
    }
}