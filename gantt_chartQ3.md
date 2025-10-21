
| Process | Arrival Time | Burst Time | Priority |
|---------|--------------|------------|----------|
| P1      | 0            | 25         | 50       |
| P2      | 0            | 30         | 75       |

## 1. FCFS

Time: 0    25   55
      |----|----|
      P1   P2
      (25) (30)

Execution Order:P1>P2
- P1:0-25(25ms)
- P2:25-55(30ms)

Turnaround Times:P1=25,P2=55
Waiting Times:P1=0, P2=25

## 2. SJF

Time: 0    25   55
      |----|----|
      P1   P2
      (25) (30)

Execution Order: P1 → P2
- P1:0-25 (25ms) 
- P2: 25-55 (30ms)

Turnaround Times: P1=25,P2=55
Waiting Times:P1=0, P2=25

## 3. Non-preemptive Priority

Time: 0    30   55
      |----|----|
      P2   P1
      (30) (25)

Execution Order: P2 → P1
- P2:0-30 (30ms) - priority 75(higher)
- P1:30-55(25ms) - priority 50 (lower)

Turnaround Times: P1=55, P2=30
Waiting Times: P1=30, P2=0

## 4. RR with Quantum = 10

Time: 0    10   20   30   40   50   55
      |----|----|----|----|----|----|
      P1   P2   P1   P2   P1   P2
      (10) (10) (10) (10) (5)  (10)

Execution Order: P1 → P2 → P1 → P2 → P1 → P2
-P1: 0-10 (10ms) -15ms remaining
-P2:10-20(10ms) -20ms remaining
-P1: 20-30 (10ms) - 5ms remaining
- P2: 30-40(10ms)- 10ms remaining
- P1:40-45(5ms) - completes
- P2:45-55 (10ms) - completes

Turnaround Times:P1=45, P2=55
Waiting Times: P1=20,P2=25

## Summary
| Algorithm | Average Waiting Time | Average Turnaround Time |
|-----------|---------------------|------------------------|
| FCFS      | 12.5 ms             | 40.0 ms                |
| SJF       | 12.5 ms             | 40.0 ms                |
| Priority  | 15.0 ms             | 42.5 ms                |
| RR (q=10) | 22.5 ms             | 50.0 ms                |

Best Performance: FCFS and SJF both achieve the minimum average waiting time of 12.5 ms.

## 5. EDF 

Assumption: Lets assume P1 has deadline = 30ms and P2 has deadline = 50ms

| Process | Arrival Time | Burst Time | Deadline |
|---------|--------------|------------|----------|
| P1      | 0            | 25         | 30       |
| P2      | 0            | 30         | 50       |

Time: 0    25   55
      |----|----|
      P1   P2
      (25) (30)

Execution Order: P1 → P2
- P1 0-25 (25ms)-deadline 30ms (earlier deadline)
- P2:25-55 (30ms) -deadline 50ms

Turnaround Times:P1=25,P2=55
Waiting Times:P1=0, P2=25

In this case, EDF scheduling results in the same execution order as FCFS and SJF because P1 has both the shorter burst time and the earlier deadline.
