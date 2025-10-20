public class FCFS {
    public static void main(String[] args) {
        int n = 4;
        int[] arrivalTime = {0, 1, 2, 3};
        int[] burstTime = {8, 4, 9, 5};

        System.out.println("Processes and their arrival and burst times:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + (i + 1) + ": Arrival Time = " + arrivalTime[i] + ", Burst Time = " + burstTime[i]);
        }

        findAverageTime(n, arrivalTime, burstTime);
    }

    static void findAverageTime(int n, int[] arrivalTime, int[] burstTime) {
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] completionTime = new int[n];
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        completionTime[0] = arrivalTime[0] + burstTime[0];
        turnaroundTime[0] = completionTime[0] - arrivalTime[0];
        waitingTime[0] = turnaroundTime[0] - burstTime[0];

        for (int i = 1; i < n; i++) {
            if (arrivalTime[i] > completionTime[i - 1]) {
                completionTime[i] = arrivalTime[i] + burstTime[i];
            } else {
                completionTime[i] = completionTime[i - 1] + burstTime[i];
            }
            turnaroundTime[i] = completionTime[i] - arrivalTime[i];
            waitingTime[i] = turnaroundTime[i] - burstTime[i];
        }

        System.out.println("\nProcess\tArrival Time\tBurst Time\tWaiting Time\tTurnaround Time");
        for (int i = 0; i < n; i++) {
            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];
            System.out.println((i + 1) + "\t\t" + arrivalTime[i] + "\t\t" + burstTime[i] + "\t\t" + waitingTime[i] + "\t\t" + turnaroundTime[i]);
        }
        System.out.println("\nAverage Waiting Time: " + (float) totalWaitingTime / n);
        System.out.println("Average Turnaround Time: " + (float) totalTurnaroundTime / n);
    }
}