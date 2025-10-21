import java.util.*;

class Process {
    int id;
    int arrivalTime;
    int burstTime;
    int priority;
    int waitingTime;
    int turnaroundTime;
    int completionTime;
    
    public Process(int id, int arrivalTime, int burstTime, int priority) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.completionTime = 0;
    }
}

public class ProcessScheduler {
    
    public static void main(String[] args) {
        Process[] processes = {
            new Process(1, 0, 2, 3),
            new Process(2, 0, 1, 1),
            new Process(3, 0, 8, 4),
            new Process(4, 0, 4, 2),
            new Process(5, 0, 5, 5)
        };
    
        System.out.println("Process Scheduling Analysis - Q2 Data");
        System.out.println("=====================================\n");
    
        System.out.println("----------------- FCFS -----------------");
        fcfsScheduling(processes.clone());
        
        System.out.println();
    
        System.out.println("----------------- SJF -----------------");
        sjfScheduling(processes.clone());
    }
    
    public static void fcfsScheduling(Process[] processes) {
        // Sort by arrival time (already sorted in this case)
        Arrays.sort(processes, Comparator.comparingInt(p -> p.arrivalTime));
        
        int currentTime = 0;
        
        System.out.println("Process ID | Waiting Time | Turnaround Time");
        System.out.println("-----------|--------------|----------------");
        
        for (Process p : processes) {
            p.waitingTime = Math.max(0, currentTime - p.arrivalTime);
            currentTime = Math.max(currentTime, p.arrivalTime) + p.burstTime;
            p.completionTime = currentTime;
            p.turnaroundTime = p.completionTime - p.arrivalTime;

            System.out.printf("     %d     |      %d        |        %d%n", 
                            p.id, p.waitingTime, p.turnaroundTime);
        }

        double avgWaitingTime = Arrays.stream(processes)
                                    .mapToInt(p -> p.waitingTime)
                                    .average()
                                    .orElse(0.0);
        double avgTurnaroundTime = Arrays.stream(processes)
                                       .mapToInt(p -> p.turnaroundTime)
                                       .average()
                                       .orElse(0.0);
        
        System.out.println("-----------|--------------|----------------");
        System.out.printf("Average    |      %.1f        |        %.1f%n", 
                        avgWaitingTime, avgTurnaroundTime);
    }
    
    public static void sjfScheduling(Process[] processes) {
        Arrays.sort(processes, Comparator.comparingInt(p -> p.burstTime));
        
        int currentTime = 0;
        
        System.out.println("Process ID | Waiting Time | Turnaround Time");
        System.out.println("-----------|--------------|----------------");
        for (Process p : processes) {
            p.waitingTime = Math.max(0, currentTime - p.arrivalTime);
            currentTime = Math.max(currentTime, p.arrivalTime) + p.burstTime;
            p.completionTime = currentTime;
            p.turnaroundTime = p.completionTime - p.arrivalTime;
            System.out.printf("     %d     |      %d        |        %d%n", 
                            p.id, p.waitingTime, p.turnaroundTime);
        }
        double avgWaitingTime = Arrays.stream(processes)
                                    .mapToInt(p -> p.waitingTime)
                                    .average()
                                    .orElse(0.0);
        double avgTurnaroundTime = Arrays.stream(processes)
                                       .mapToInt(p -> p.turnaroundTime)
                                       .average()
                                       .orElse(0.0);
        
        System.out.println("-----------|--------------|----------------");
        System.out.printf("Average    |      %.1f        |        %.1f%n", 
                        avgWaitingTime, avgTurnaroundTime);
    }
}
