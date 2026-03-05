import java.util.*;
import java.io.*;

public class SJF {

    public static void main(String[] args) throws Exception {

        // Here, the arrays will hold the process information.
        int[] pid = new int[10];
        int[] arrivalTime = new int[10];
        int[] burstTime = new int[10];
        int[] priority = new int[10];
        int n = 0;

        // This opens the processes.txt file to get the data.
        Scanner sc = new Scanner(new File("processes.txt"));
        sc.nextLine(); // This will skip the header and not read that.

        while (sc.hasNextInt()) { // This goes through the .txt file line by line.
            pid[n] = sc.nextInt();
            arrivalTime[n] = sc.nextInt();
            burstTime[n] = sc.nextInt();
            priority[n] = sc.nextInt();
            n++;
        }
        sc.close();

        System.out.println("Shortest Job First (SJF)");

        // This will carry the result and the Gantt chart information.
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] finishTime = new int[n];
        int[] ganttPid = new int[100];
        int[] ganttStart = new int[100];
        int[] ganttEnd = new int[100];
        int ganttSize = 0;

        // This will make sure that a process doesn't repeat.
        boolean[] done = new boolean[n];
        int currentTime = 0;
        int completed = 0;

        while (completed < n) {
            // This is check through all processes and find the shortest one that has already arrived.
            int shortest = -1;
            for (int i = 0; i < n; i++) {
                if (!done[i] && arrivalTime[i] <= currentTime) {
                    if (shortest == -1 || burstTime[i] < burstTime[shortest]) {
                        shortest = i;
                    }
                }
            }

            // Now, if nothing is ready, the time will be up 1.
            if (shortest == -1) {
                currentTime++;
                continue;
            }

            // This will take the shortest process and calculate the time for it.
            finishTime[shortest] = currentTime + burstTime[shortest];
            turnaroundTime[shortest] = finishTime[shortest] - arrivalTime[shortest];
            waitingTime[shortest] = turnaroundTime[shortest] - burstTime[shortest];

            // THen, this will save for the Gantt chart for the SJF.
            ganttPid[ganttSize] = pid[shortest];
            ganttStart[ganttSize] = currentTime;
            ganttEnd[ganttSize] = finishTime[shortest];
            ganttSize++;

            currentTime = finishTime[shortest];
            done[shortest] = true;
            completed++;
        }

        // This will print out the Gantt chart, gathering the data stored.
        System.out.print("Gantt Chart:\n| ");
        for (int i = 0; i < ganttSize; i++) {
            System.out.print("P" + ganttPid[i] + " | ");
        }
        System.out.println();
        for (int i = 0; i < ganttSize; i++) {
            System.out.printf("%-5d", ganttStart[i]);
        }
        System.out.println(ganttEnd[ganttSize - 1]);
        System.out.println();

        // This will print the result table.
        System.out.println("PID  Arrival  Burst  Waiting  Turnaround");
        System.out.println("------------------------------------------");

        double totalWT = 0, totalTAT = 0;
        int totalBurst = 0, maxFinish = 0;

        for (int i = 0; i < n; i++) {
            System.out.printf("P%-3d %-8d %-6d %-8d %-10d%n",
                pid[i], arrivalTime[i], burstTime[i],
                waitingTime[i], turnaroundTime[i]);
            totalWT += waitingTime[i];
            totalTAT += turnaroundTime[i];
            totalBurst += burstTime[i];
            if (finishTime[i] > maxFinish) maxFinish = finishTime[i];
        }

        // THis will calculate for the CPU utilizaition.
        System.out.println("------------------------------------------");
        System.out.printf("Average Waiting Time    : %.2f%n", totalWT / n);
        System.out.printf("Average Turnaround Time : %.2f%n", totalTAT / n);
        System.out.printf("CPU Utilization         : %.2f%%%n", (double) totalBurst / maxFinish * 100);
    }
}
