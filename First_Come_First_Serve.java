import java.util.*;
import java.io.*;

public class FCFS {

    public static void main(String[] args) throws Exception {
        // Here, the arrays will hold the information.
        int[] pid = new int[10];
        int[] arrivalTime = new int[10];
        int[] burstTime = new int[10];
        int[] priority = new int[10];
        int n = 0;

        // This opens the processes.txt file to get the data.
        Scanner sc = new Scanner(new File("processes.txt"));
        sc.nextLine(); // This prevents from the header to be read.

        while (sc.hasNextInt()) { // This goes through the .txt file line by line.
            pid[n] = sc.nextInt();
            arrivalTime[n] = sc.nextInt();
            burstTime[n] = sc.nextInt();
            priority[n] = sc.nextInt();
            n++;
        }
        sc.close();

        System.out.println("First Come First Served (FCFS)");

        // This is going to sort the processes by which arrived first using bubble sorting.
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arrivalTime[j] > arrivalTime[j + 1]) {
                    int temp; // This will swap everything so that they are still lined up correctly.
                    temp = pid[j]; pid[j] = pid[j+1]; pid[j+1] = temp;
                    temp = arrivalTime[j]; arrivalTime[j] = arrivalTime[j+1]; arrivalTime[j+1] = temp;
                    temp = burstTime[j]; burstTime[j] = burstTime[j+1]; burstTime[j+1] = temp;
                    temp = priority[j]; priority[j] = priority[j+1]; priority[j+1] = temp;
                }
            }
        }
        
        // This will carry the result and the Gantt chart information.
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] finishTime = new int[n];
        int[] ganttPid = new int[100];
        int[] ganttStart = new int[100];
        int[] ganttEnd = new int[100];
        int ganttSize = 0;

        int currentTime = 0;

        for (int i = 0; i < n; i++) { // Here, if the CPU is sitting and waiting, then it will go ahead to when the next process shows.
            if (currentTime < arrivalTime[i]) {
                currentTime = arrivalTime[i];
            }

            // This will run each process and will calcuate the time.
            finishTime[i] = currentTime + burstTime[i];
            turnaroundTime[i] = finishTime[i] - arrivalTime[i];
            waitingTime[i] = turnaroundTime[i] - burstTime[i];

            // THen, this will save for the Gantt chart.
            ganttPid[ganttSize] = pid[i];
            ganttStart[ganttSize] = currentTime;
            ganttEnd[ganttSize] = finishTime[i];
            ganttSize++;

            currentTime = finishTime[i];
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
