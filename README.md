# CPU Scheduling Algorithms Simulation (FCFS, SJF, Round Robin)
CSPC 12 – Operating Systems | Java Swing GUI

## Paano i-run sa VS Code
1. I-install ang **Extension Pack for Java** (kung wala pa) at ang JDK 8 o mas bago.
2. File > Open Folder > piliin ang `CPUSchedulingSimulation`.
3. Buksan ang `src/Main.java` at i-click ang **Run** sa itaas ng `main` method.

## Paano i-run ang .jar
    java -jar CPUSchedulingSimulation.jar
(o i-double-click ang jar file)

## Paano i-build ulit ang .jar (terminal)
    mkdir out
    javac -d out src/*.java
    jar cfe CPUSchedulingSimulation.jar Main -C out .

## Mga file
- Process.java – process data + WT/TAT computation
- GanttBlock.java – isang block sa Gantt chart
- SchedulingResult.java – resulta ng isang run (averages)
- Scheduler.java – FCFS, SJF (non-preemptive), Round Robin
- GanttChartPanel.java – gumuguhit ng Gantt chart
- MainFrame.java – GUI
- Main.java – entry point
