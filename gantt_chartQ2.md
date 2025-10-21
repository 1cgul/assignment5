| Process | Arrival Time | Burst Time | Priority |
|---------|--------------|------------|----------|
| P1      | 0            | 2          | 3        |
| P2      | 0            | 1          | 1        |
| P3      | 0            | 8          | 4        |
| P4      | 0            | 4          | 2        |
| P5      | 0            | 5          | 5        |

## 1. FCFS

Time: 0    2    3    11   15   20
      |----|----|----|----|----|
      P1   P2   P3   P4   P5
      (2)  (1)  (8)  (4)  (5)


Execution Order:P1 > P2 > P3 > P4 > P5
- P1: 0-2(2ms)
- P2: 2-3(1ms) 
- P3: 3-11(8ms)
- P4:11-15 (4ms)
- P5: 15-20 (5ms)

Turnaround Times:P1=2, P2=3, P3=11, P4=15, P5=20
Waiting Times: P1=0, P2=2, P3=3, P4=11, P5=15

## 2.SJF
Time: 0    1    3    7    12   20
      |----|----|----|----|----|
      P2   P1   P4   P5   P3
      (1)  (2)  (4)  (5)  (8)


Execution Order: P2 > P1 > P4 > P5 > P3
- P2: 0-1 (1ms)
- P1:1-3 (2ms)
- P4:3-7 (4ms)
- P5: 7-12(5ms)
- P3: 12-20(8ms)

Turnaround Times: P1=3,P2=1, P3=20, P4=7, P5=12
Waiting Times: P1=1,P2=0, P3=12, P4=3, P5=7

## 3.Non-preemptive Priority

Time: 0    1    3    7    12   20
      |----|----|----|----|----|
      P2   P1   P4   P5   P3
      (1)  (2)  (4)  (5)  (8)


Execution Order: P2 → P1 → P4 → P5 → P3
- P2: 0-1 (1ms) - priority 1 (highest)
- P1: 1-3 (2ms) - priority 3
- P4: 3-7 (4ms) - priority 2
- P5: 7-12 (5ms) - priority 5
- P3: 12-20 (8ms) - priority 4 (lowest)

Turnaround Times: P1=3, P2=1, P3=20, P4=7, P5=12
Waiting Times: P1=1, P2=0, P3=12, P4=3, P5=7

## 4. RR with Quantum = 2


Time: 0    2    3    5    7    9    11   13   15   17   20
      |----|----|----|----|----|----|----|----|----|----|
      P1   P2   P3   P4   P5   P3   P4   P5   P3   P5
      (2)  (1)  (2)  (2)  (2)  (2)  (2)  (2)  (2)  (1)

Execution Order: P1 → P2 → P3 → P4 → P5 → P3 → P4 → P5 → P3 → P5
- P1: 0-2 (2ms) -completes
-P2:2-3(1ms) - completes
- P3: 3-5 (2ms) -6ms remaining
-P4: 5-7(2ms) - 2ms remaining
-P5: 7-9 (2ms) - 3ms remaining
- P3:9-11 (2ms) -4ms remaining
-P4:11-13 (2ms) - completes
- P5:13-15 (2ms) -1ms remaining
-P3: 15-17 (2ms) - 2ms remaining
- P5: 17-18 (1ms)- completes
- P3:18-20 (2ms) -completes

Turnaround Times: P1=2, P2=3, P3=20,P4=13,P5=18
Waiting Times: P1=0, P2=2,P3=12, P4=9,P5=13

## Summary
| Algorithm | Average Waiting Time | Average Turnaround Time |
|-----------|---------------------|------------------------|
| FCFS      | 6.2 ms              | 10.2 ms                |
| SJF       | 4.6 ms              | 8.6 ms                 |
| Priority  | 4.6 ms              | 8.6 ms                 |
| RR (q=2)  | 7.2 ms              | 11.2 ms                |

Best Performance: SJF and Priority scheduling both achieve the minimum average waiting time of 4.6 ms.
