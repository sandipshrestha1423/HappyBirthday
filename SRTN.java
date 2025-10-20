public class SRTN {
    public static void main(String[] args) {
        int n = 4;
        int[] arrivalTime = {0, 1, 2, 3};
        int[] burstTime = {8, 4, 9, 5};
        int[] remainingTime = new int[n];
        int[] processId = {1, 2, 3, 4};

        System.out.println("Processes and their arrival and burst times:");
        for (int i = 0; i < n; i++) {
            remainingTime[i] = burstTime[i];
            System.out.println("Process " + processId[i] + ": Arrival Time = " + arrivalTime[i] + ", Burst Time = " + burstTime[i]);
        }

        int completed = 0;
        int currentTime = 0;
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];

        while (completed != n) {
            int shortestProcessIndex = -1;
            int shortestTime = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (arrivalTime[i] <= currentTime && remainingTime[i] < shortestTime && remainingTime[i] > 0) {
                    shortestTime = remainingTime[i];
                    shortestProcessIndex = i;
                }
            }

            if (shortestProcessIndex == -1) {
                currentTime++;
            } else {
                remainingTime[shortestProcessIndex]--;
                currentTime++;

                if (remainingTime[shortestProcessIndex] == 0) {
                    completed++;
                    turnaroundTime[shortestProcessIndex] = currentTime - arrivalTime[shortestProcessIndex];
                    waitingTime[shortestProcessIndex] = turnaroundTime[shortestProcessIndex] - burstTime[shortestProcessIndex];
                }
            }
        }

        System.out.println("\nProcess\tArrival Time\tBurst Time\tWaiting Time\tTurnaround Time");
        float totalWaitingTime = 0;
        float totalTurnaroundTime = 0;
        for (int i = 0; i < n; i++) {
            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];
            System.out.println(processId[i] + "\t\t" + arrivalTime[i] + "\t\t" + burstTime[i] + "\t\t" + waitingTime[i] + "\t\t" + turnaroundTime[i]);
        }

        System.out.println("\nAverage Waiting Time: " + (totalWaitingTime / n));
        System.out.println("Average Turnaround Time: " + (totalTurnaroundTime / n));
    }
}