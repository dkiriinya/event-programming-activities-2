# Activity 3: "Procedural vs. Event-Driven" — Analysis, Comparison & Reflection

**Author:** Don Gitonga

## Step 2: Procedural Calculator Questions

1. **What is the exact order of steps in this program?**  
   1) Initialize `Scanner` and print header → 2) Prompt for and read `num1` → 3) Prompt for and read `operator` → 4) Prompt for and read `num2` → 5) Compute `result` via `switch` (handling division by zero or invalid operator) → 6) Display the formatted result → 7) Close `Scanner` and exit.

2. **What happens if the user enters the wrong input at step 2?**  
   The program still continues to step 3 and asks for the second number before reaching the `switch` statement's `default` case, where it prints `"Invalid operator"`, closes the scanner, and terminates immediately. (If the user enters non-numeric text at step 1 or 3, `scanner.nextDouble()` throws an `InputMismatchException` and crashes the program.)

3. **Can the user calculate again without restarting the program?**  
   **No.** Once `main()` reaches the end (or returns early on an error), the program exits completely. The user must re-run the program to perform another calculation.

4. **Who controls the flow of this program — the user or the program?**  
   **The program** controls the flow. It dictates the strict top-to-bottom sequence of prompts, and the user is forced to respond in that exact order.

---

## Step 3: Event-Driven Calculator Questions

1. **Can the user click buttons in any order?**  
   **Yes.** All 16 buttons are available simultaneously on the screen, so the user can click digits, change operators, press Clear (`C`), or press Equals (`=`) at any time in any sequence.

2. **What happens if the user makes a mistake?**  
   The user can recover immediately without crashing or restarting—for instance, clicking `C` resets the display and state to `0`, or clicking another operator button replaces the chosen operator. Even dividing by zero displays `"Error"` and lets the user keep using the calculator.

3. **Can the user calculate again without restarting?**  
   **Yes.** The window remains open and the Swing Event Dispatch Thread (EDT) stays alive waiting for new button-click events indefinitely until the user closes the window.

4. **Who controls the flow — the user or the program?**  
   **The user** controls the flow (Inversion of Control). The program sets up components, registers listeners, and waits passively until the user triggers events.

5. **How many event handlers are in this program?**  
   There are **4 event handler definitions** in the code (one inside `createNumberButton`, one inside `createOperatorButton`, one inside `createEqualsButton`, and one inside `createClearButton`), which produce **16 registered `ActionListener` instances** at runtime—one attached to each of the 16 `JButton` components (`0`–`9`, `+`, `-`, `*`, `/`, `=`, `C`).

---

## Step 4: Comparison Table

| ASPECT | PROCEDURAL | EVENT-DRIVEN |
| :--- | :--- | :--- |
| **Who controls the flow?** | The **program** controls the flow in a fixed, predetermined sequence. | The **user** (and external events) controls the flow via Inversion of Control. |
| **Can user make mistakes and recover easily?** | **No** — invalid input often terminates or crashes the program, requiring a full restart. | **Yes** — the user can press Clear (`C`), choose another button, or recover gracefully from errors while the app stays running. |
| **Can user interact in any order?** | **No** — the user must supply inputs in the exact order requested by the prompts. | **Yes** — the user can interact with any enabled UI control in any order at any time. |
| **How many possible execution paths?** | Very few, linear, and predictable (essentially one main path plus error exits). | Virtually unlimited, depending on the sequence and timing of user/system events. |
| **Code organization** | Sequential steps inside `main()` or top-down helper procedures executed in order. | Modular UI components paired with small, independent event listener/handler callbacks managing shared state. |
| **User experience** | Rigid, text-based, single-shot interaction that feels restrictive for interactive tasks. | Responsive, flexible, intuitive, and continuous—users feel directly in control. |

---

## Step 5: Written Reflection

Procedural and event-driven programming differ fundamentally in who drives execution: a procedural program runs step-by-step from start to finish while dictating what the user must do next, whereas an event-driven program sets up components, registers listeners, and waits for external events to trigger specific handlers. In the procedural calculator, a single mistake ends the session and every new calculation requires restarting the program, while the event-driven calculator lets the user press digits, switch operators, clear mistakes, and compute repeatedly in any order. For interactive applications, I strongly prefer the event-driven approach because it puts the user in charge instead of locking them into a rigid script. Event-driven programming is far better suited for graphical user interfaces because GUIs expose many simultaneous controls—buttons, text fields, menus, and windows—whose activation order cannot be predicted in advance. By decomposing behavior into discrete event handlers executed on the Event Dispatch Thread, developers can build interfaces that stay responsive, handle errors gracefully, and scale cleanly as new features are added.
