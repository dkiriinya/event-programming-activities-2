# Bug Fix Documentation

**Author:** Don Gitonga

## Bug 1: Blocking the EDT
- **Symptom:** UI freezes completely for 5 seconds when the "Process" button is clicked; the window cannot be moved, resized, or interacted with until the delay ends.
- **Cause:** `Thread.sleep(5000)` was executed directly inside the `ActionListener`, which runs on Swing's Event Dispatch Thread (EDT), blocking the event loop from processing any other events or repainting.
- **Fix:** Run the 5-second operation inside a separate background thread and marshal the UI update back onto the EDT using `SwingUtilities.invokeLater()`.
- **Code Change:** In `Bug1_BlockingEDT.java`, disabled `processButton` and set `statusLabel` to `"Processing..."`, wrapped `Thread.sleep(5000)` inside `new Thread(() -> { ... }).start()`, and placed `statusLabel.setText("Done!")` and `processButton.setEnabled(true)` inside `SwingUtilities.invokeLater(() -> { ... })`.

## Bug 2: Missing Listener
- **Symptom:** Clicking the "Increment" button does nothing; the label stays stuck at `"Count: 0"`.
- **Cause:** No `ActionListener` was registered on `incrementButton`, so button-click events had no handler attached to respond to them.
- **Fix:** Registered an `ActionListener` on `incrementButton` to increment `count` and update `countLabel`.
- **Code Change:** In `Bug2_MissingListener.java`, added `incrementButton.addActionListener(e -> { count++; countLabel.setText("Count: " + count); });`.

## Bug 3: Wrong Thread
- **Symptom:** Violates Swing's single-thread rule, leading to race conditions, erratic display updates, or potential crashes; clicking "Start Clock" repeatedly also spawned redundant background threads.
- **Cause:** `timeLabel.setText("Time: " + new Date())` was invoked directly from a background `Thread` instead of the EDT, and `running` was not declared `volatile` or guarded against repeated clicks.
- **Fix:** Wrapped the `timeLabel.setText(...)` call inside `SwingUtilities.invokeLater()`, declared `running` as `volatile`, guarded against starting duplicate clock threads, and marked the background thread as a daemon thread.
- **Code Change:** In `Bug3_WrongThread.java`, changed `running` to `private volatile boolean running = false;`, disabled `startButton` on first click, computed `String currentTime = "Time: " + new Date();`, and updated the label via `SwingUtilities.invokeLater(() -> timeLabel.setText(currentTime))`.

## Bug 4: Memory Leak
- **Symptom:** Memory usage grows continuously over time as buttons are added and removed, and new button numbering continues increasing from the old list size instead of resetting.
- **Cause:** `removeButton`'s `ActionListener` called `buttonPanel.removeAll()` to remove buttons from the UI container, but never cleared `createdButtons`, so the `ArrayList` retained strong references to every removed `JButton` and prevented garbage collection.
- **Fix:** Clear `createdButtons` whenever all buttons are removed from `buttonPanel`.
- **Code Change:** In `Bug4_MemoryLeak.java`, added `createdButtons.clear();` inside `removeButton.addActionListener(...)` before `buttonPanel.removeAll()`, `revalidate()`, and `repaint()`.
