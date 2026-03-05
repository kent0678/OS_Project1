public class Memory {

    public static void main(String[] args) {

        // These are the memory blocks available in the system.
        int[] blockSize    = {100, 500, 200, 300, 600};
        int[] originalSize = {100, 500, 200, 300, 600};
        int numBlocks = 5;

        // THe memory that each block needs.
        int[] processSize = {212, 417, 112, 426, 50};
        int numProcesses = 5;

        // This tracks which block each process gets. -1 means not allocated
        int[] allocation = new int[numProcesses];
        for (int i = 0; i < numProcesses; i++) {
            allocation[i] = -1;
        }

        System.out.println("First-Fit Memory Allocation\n");

        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numBlocks; j++) {
                if (blockSize[j] >= processSize[i]) {
                    allocation[i] = j;
                    blockSize[j] -= processSize[i]; // This will reduce block size.
                    break; // It stops when the first fit is found.
                }
            }
        }

        System.out.printf("%-12s %-15s %-15s %-15s%n",
            "Process", "Size Needed", "Block Assigned", "Remaining");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < numProcesses; i++) {
            if (allocation[i] != -1) {
                System.out.printf("P%-11d %-15d Block %-9d %-15d%n",
                    i + 1,
                    processSize[i],
                    allocation[i] + 1,
                    blockSize[allocation[i]]);
            } else {
                System.out.printf("P%-11d %-15d %-15s %-15s%n",
                    i + 1,
                    processSize[i],
                    "Not Allocated",
                    "N/A");
            }
        }

        // Outputs the summary.
        System.out.println();
        System.out.println("Memory Block Summary:");
        System.out.printf("%-8s %-15s %-15s %-15s%n",
            "Block", "Original", "Used", "Remaining");
        System.out.println("------------------------------------------------------");

        for (int i = 0; i < numBlocks; i++) {
            int used = originalSize[i] - blockSize[i];
            System.out.printf("%-8d %-15d %-15d %-15d%n",
                i + 1, originalSize[i], used, blockSize[i]);
        }
    }
}
