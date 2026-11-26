# Activity 6: Final Self-Assessment & Week 1 Summary

**Author:** Don Gitonga

## Part 1: Self-Assessment Answers

### Learning Outcome 1: Define EDP Components

1. **What is an event? Give two examples.**  
   An **event** is a notable occurrence or state change detected by a system, typically encapsulated as an event object carrying metadata (such as timestamp, source, or key code).  
   *Examples:* Clicking a button (`ActionEvent`), pressing a keyboard key (`KeyEvent`), or a countdown timer reaching zero.

2. **What is an event source? Give two examples.**  
   An **event source** is the component, hardware sensor, or object that originates and fires events when an interaction or change occurs.  
   *Examples:* A Swing `JButton`, a `JTextField`, an ATM card slot, or a traffic light pedestrian button.

3. **What is an event listener? Give two examples.**  
   An **event listener** is an interface or registered subscriber object that waits for notifications from one or more event sources about specific event types.  
   *Examples:* Java Swing's `ActionListener` (listens for button clicks/menu selections) and `MouseListener` (listens for mouse clicks/entry/exit).

4. **What is an event handler? Give two examples.**  
   An **event handler** is the callback method or block of code executed by a listener in response to an event.  
   *Examples:* The `actionPerformed(ActionEvent e)` method (or lambda `e -> { ... }`) that computes a calculator expression on `=` click, or a handler that turns on smart home lights when a toggle button is pressed.

5. **Diagram showing how these four components relate to each other:**

```text
  [External Trigger: Click / Key / Sensor]
                     |
                     v
            +----------------+
            |  Event Source  |  (e.g., JButton)
            +----------------+
                     | fires
                     v
            +----------------+
            |  Event Object  |  (e.g., ActionEvent)
            +----------------+
                     | dispatched via Event Queue & Loop (EDT)
                     v
            +----------------+
            | Event Listener |  (e.g., ActionListener)
            +----------------+
                     | invokes
                     v
            +----------------+
            | Event Handler  |  (e.g., actionPerformed / lambda)
            +----------------+
                     | updates
                     v
            [Application State & GUI]
```

---

### Learning Outcome 2: Compare Paradigms

6. **How does procedural programming differ from event-driven programming?**  
   In **procedural programming**, the program controls execution flow sequentially from top to bottom through fixed steps and procedure calls. In **event-driven programming**, control is inverted (**Inversion of Control**): the program registers listeners and waits in an event loop while the user or external system events determine which handlers run and in what order. *(By contrast, functional programming emphasizes composing pure, stateless functions and immutable transformations.)*

7. **What is the main advantage of event-driven programming for GUIs?**  
   GUIs present many interactive controls simultaneously, and users can click, type, or resize in any unpredictable order. Event-driven programming naturally supports asynchronous, non-linear user interactions while keeping the interface continuously responsive without restarting.

8. **In which scenario would you choose procedural programming over event-driven?**  
   Procedural programming is ideal for linear, non-interactive batch scripts, command-line data-processing pipelines, mathematical/scientific computations, or scheduled ETL jobs where inputs are known upfront and steps execute in a strict deterministic sequence.

---

### Learning Outcome 3: Event Loop and Queue

9. **What is the event loop? What does it do?**  
   The **event loop** is a continuously running runtime loop that checks the event queue, removes the next pending event, and dispatches it to the appropriate registered listener/handler before repeating for the next event.

10. **What is the event queue? How does it work?**  
    The **event queue** is a FIFO (First-In, First-Out) buffer that stores incoming events as they arrive from user inputs, timers, or OS messages, ensuring events are preserved and processed in order without being lost when several occur rapidly.

11. **Why should the event loop never be blocked?**  
    Because a single event loop handles both input dispatching and UI rendering/repainting. Blocking it with a slow operation (like `Thread.sleep()`, network calls, or heavy computation) prevents all queued events and repaints from running, causing the entire GUI to freeze.

12. **What is the EDT in Java Swing?**  
    The **EDT (Event Dispatch Thread)** is Java Swing's dedicated single thread that runs the event loop, dispatches Swing/AWT events to listeners, and performs all UI creation, modification, and painting. Swing components are not thread-safe, so all GUI creation and updates must run on the EDT (e.g., via `SwingUtilities.invokeLater()`).

---

### Learning Outcome 4: Real-World Examples

13. **List five real-world event-driven systems.**  
    1) ATM Machine, 2) Elevator Control System, 3) Microwave Oven, 4) Traffic Light Controller, 5) Smartphone / Web Browser UI.

14. **For one system, identify all four EDP components.**  
    *System: Elevator Operation*  
    - **Event Source:** Hallway "Up" call button  
    - **Event:** Button pressed  
    - **Listener:** Elevator dispatch controller  
    - **Handler:** Illuminate button light, assign nearest available car, and command motor to travel to that floor  

15. **Why are most modern applications event-driven?**  
    Modern web, mobile, desktop, and IoT applications must react immediately to unpredictable human interactions, network messages, hardware sensors, and background timers concurrently. Event-driven architecture decouples event producers from consumers, maximizes responsiveness, and avoids wasting CPU cycles on busy-waiting loops.

**Self-Assessment Score:** 15 / 15 — All four Week 1 learning outcomes achieved.

---

## Part 2: One-Page Week 1 Summary

### Key Definitions
- **Event:** An object representing a state change or external occurrence (click, key press, timer tick, sensor trigger).
- **Event Source:** The component or device that produces and fires events.
- **Event Listener:** A subscriber registered on a source to receive notifications when specific events occur.
- **Event Handler:** The callback logic executed when a listener receives an event.
- **Event Queue:** A FIFO buffer holding pending events awaiting dispatch.
- **Event Loop / EDT:** The continuous loop (Swing's Event Dispatch Thread) that dequeues events and invokes handlers while managing UI painting.

### Core Architecture Diagram

```text
[Sources: Buttons, Keys, Timers] --> [Event Queue (FIFO)] --> [Event Loop / EDT] --> [Listeners & Handlers]
                                                                      ^                       |
                                                                      |   invokeLater()       | (Heavy work offloaded
                                                                      +--- [UI Update] <----- [Background Thread]
```

### Helpful Java Swing Code Patterns

**1. Starting a Swing app safely on the EDT:**
```java
SwingUtilities.invokeLater(() -> new MyFrame().setVisible(true));
```

**2. Registering an Event Handler with a Lambda:**
```java
incrementButton.addActionListener(e -> {
    count++;
    countLabel.setText("Count: " + count);
});
```

**3. Avoiding EDT Blocking & Updating UI Safely from a Background Thread:**
```java
processButton.addActionListener(e -> {
    new Thread(() -> {
        doSlowWork(); // Runs off the EDT
        SwingUtilities.invokeLater(() -> statusLabel.setText("Done!")); // Runs on EDT
    }).start();
});
```

### Questions for Week 2 (The Observer Pattern)
1. How does Java's listener model generalize into the classic **Observer Design Pattern** for custom domain models outside Swing?
2. What are best practices for unregistering listeners (or using weak references) to prevent memory leaks in large multi-screen applications?
3. When should I prefer `SwingWorker` over raw `new Thread(...)` + `SwingUtilities.invokeLater(...)` for progress updates and task cancellation?
