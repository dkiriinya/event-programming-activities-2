# Week 1: Event-Driven Programming (EDP) in Java — Practical Activities

**Author:** Don Gitonga

Complete deliverables for all six Week 1 self-paced practical activities in Event-Driven Programming with Java Swing.

## Repository Structure

| Activity | Deliverable(s) | Path |
| :--- | :--- | :--- |
| **Activity 1** | Real-World EDP Scavenger Hunt (8+ systems table + Self-Check) | `Activity1_EDP_Scavenger_Hunt.md` |
| **Activity 2** | Event Loop Physical Simulation & Reflection | `Activity2_Event_Loop_Reflection.md` |
| **Activity 3** | Procedural & Event-Driven Calculators + Comparison & Reflection | `Week1_EDP/procedural/ProceduralCalculator.java`<br>`Week1_EDP/eventdriven/EventDrivenCalculator.java`<br>`Week1_EDP/Activity3_Comparison_and_Reflection.md` |
| **Activity 4** | Debug the Event Handler (4 Fixed Java Files + Documentation) | `BugFixChallenge/Bug1_BlockingEDT.java`<br>`BugFixChallenge/Bug2_MissingListener.java`<br>`BugFixChallenge/Bug3_WrongThread.java`<br>`BugFixChallenge/Bug4_MemoryLeak.java`<br>`BugFixChallenge/BugFixes.md` |
| **Activity 5** | Parking Garage System Design + Java Swing Prototype | `Activity5_SystemDesign/SystemDesign.md`<br>`Activity5_SystemDesign/ParkingGaragePrototype.java` |
| **Activity 6** | Final Self-Assessment (15 Qs) + One-Page Week 1 Summary | `Activity6_Self_Assessment_and_Summary.md` |

## How to Compile & Run

Requires JDK 11+ (verified with OpenJDK 21).

### Activity 3: Calculators
```bash
# Procedural Calculator
javac Week1_EDP/procedural/ProceduralCalculator.java
java -cp Week1_EDP/procedural ProceduralCalculator

# Event-Driven Calculator (Swing GUI)
javac Week1_EDP/eventdriven/EventDrivenCalculator.java
java -cp Week1_EDP/eventdriven EventDrivenCalculator
```

### Activity 4: Bug Fix Challenge
```bash
javac BugFixChallenge/*.java
java -cp BugFixChallenge Bug1_BlockingEDT
java -cp BugFixChallenge Bug2_MissingListener
java -cp BugFixChallenge Bug3_WrongThread
java -cp BugFixChallenge Bug4_MemoryLeak
```

### Activity 5: Parking Garage Prototype
```bash
javac Activity5_SystemDesign/ParkingGaragePrototype.java
java -cp Activity5_SystemDesign ParkingGaragePrototype
```
