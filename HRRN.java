public class HRRN {
    public static void main(String[] args) {
        int n = 5;
        int[] arrivalTime = {0, 2, 4, 6, 8};
        int[] burstTime = {3, 6, 4, 5, 2};
        int[] processId = {1, 2, 3, 4, 5};
        boolean[] isCompleted = new boolean[n];

        System.out.println("Processes and their arrival and burst times:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + processId[i] + ": Arrival Time = " + arrivalTime[i] + ", Burst Time = " + burstTime[i]);
        }

        int completed = 0;
        int currentTime = 0;
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];

        while (completed != n) {
            int selectedProcess = -1;
            double maxResponseRatio = -1;

            for (int i = 0; i < n; i++) {
                if (arrivalTime[i] <= currentTime && !isCompleted[i]) {
                    double responseRatio = (double) (currentTime - arrivalTime[i] + burstTime[i]) / burstTime[i];
                    if (responseRatio > maxResponseRatio) {
                        maxResponseRatio = responseRatio;
                        selectedProcess = i;
                    }
                }
            }

            if (selectedProcess == -1) {
                currentTime++;
            } else {
                int completionTime = currentTime + burstTime[selectedProcess];
                turnaroundTime[selectedProcess] = completionTime - arrivalTime[selectedProcess];
                waitingTime[selectedProcess] = turnaroundTime[selectedProcess] - burstTime[selectedProcess];
                isCompleted[selectedProcess] = true;
                currentTime = completionTime;
                completed++;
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