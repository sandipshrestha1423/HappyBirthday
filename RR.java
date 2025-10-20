public class RR {
    public static void main(String[] args) {
        int n = 4;
        int[] burstTime = {5, 3, 8, 6};
        int[] remainingBurstTime = new int[n];
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int timeQuantum = 3;

        System.out.println("Processes and their burst times:");
        for (int i = 0; i < n; i++) {
            remainingBurstTime[i] = burstTime[i];
            System.out.println("Process " + (i + 1) + ": Burst Time = " + burstTime[i]);
        }
        System.out.println("Time Quantum: " + timeQuantum);

        int completed = 0;
        int currentTime = 0;
        while (completed != n) {
            boolean flag = false;
            for (int i = 0; i < n; i++) {
                if (remainingBurstTime[i] > 0) {
                    flag = true;
                    if (remainingBurstTime[i] > timeQuantum) {
                        currentTime += timeQuantum;
                        remainingBurstTime[i] -= timeQuantum;
                    } else {
                        currentTime += remainingBurstTime[i];
                        waitingTime[i] = currentTime - burstTime[i];
                        remainingBurstTime[i] = 0;
                        completed++;
                    }
                }
            }
            if (!flag) {
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            turnaroundTime[i] = waitingTime[i] + burstTime[i];
        }

        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");
        float totalWaitingTime = 0;
        float totalTurnaroundTime = 0;
        for (int i = 0; i < n; i++) {
            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];
            System.out.println((i + 1) + "\t\t" + burstTime[i] + "\t\t" + waitingTime[i] + "\t\t" + turnaroundTime[i]);
        }

        System.out.println("\nAverage Waiting Time: " + (totalWaitingTime / n));
        System.out.println("Average Turnaround Time: " + (totalTurnaroundTime / n));
    }
}