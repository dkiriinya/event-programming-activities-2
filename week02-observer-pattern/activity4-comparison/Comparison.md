# Comparison of Event Notification Mechanisms in Java

| Feature | Custom Observer | `java.util.Observer` | `PropertyChangeListener` | JavaFX Bindings |
| :--- | :--- | :--- | :--- | :--- |
| **Push or Pull?** | Both possible | Pull (by default) | Push (carries old + new values) | Push (reactive properties/invalidation & change listeners) |
| **Is it deprecated?** | No | Yes (Java 9+) | No | No |
| **Requires inheritance?** | No (interface) | Yes (must extend `Observable` class) | No (uses composition via `PropertyChangeSupport`) | No (uses property fields / composition) |
| **Thread-safe?** | Depends on your implementation (e.g., `CopyOnWriteArrayList`) | No (limited synchronization; not safe for compound updates) | Yes (with proper setup; `PropertyChangeSupport` uses a thread-safe map/array copy) | Yes (designed for the JavaFX Application Thread with thread-safe update utilities) |
| **Auto-generates boilerplate?** | No (you write list & notify logic) | No (still need `setChanged()` / casting) | Yes (via `PropertyChangeSupport`) | Yes (built-in `SimpleStringProperty`, `bind()`, etc.) |
| **Best for...** | Plain Java & custom domain event systems | Legacy codebases only | JavaBeans & Swing applications | Modern JavaFX GUI applications |
| **Can have multiple listeners?** | Yes | Yes | Yes | Yes |
| **Can be typed to send any data?** | Yes (strongly typed method signatures / generics) | No (untyped `Object`) | Limited (`oldValue`/`newValue` are `Object`, not generic) | Yes (strongly typed `Property<T>`, `StringProperty`, `IntegerProperty`, etc.) |
| **Recommended today?** | Yes | No | Only for JavaBeans / Swing / legacy maintenance | Yes |

## Which One Should You Use?

- For a **plain Java project with custom needs** → **Custom Observer**
- For a **JavaFX application** → **JavaFX Bindings**
- For **legacy code using JavaBeans / Swing** → **PropertyChangeListener**
- **Never** → **`java.util.Observer` / `java.util.Observable`**

---

## Step 4: Self-Check Answers

1. **Which mechanism carries both the old and new value of a property?**  
   `PropertyChangeListener` (via `PropertyChangeEvent.getOldValue()` and `getNewValue()`, and also JavaFX `ChangeListener` provides `oldValue`/`newValue`).

2. **Which mechanism requires a helper class to manage the listener list?**  
   `PropertyChangeListener`, which delegates listener management and event firing to `PropertyChangeSupport`.

3. **Which two mechanisms are recommended for modern Java?**  
   **Custom Observer** (for general/plain Java projects) and **JavaFX Bindings** (for JavaFX UI applications).

4. **Which mechanism is deprecated and should be avoided?**  
   `java.util.Observer` and `java.util.Observable` (deprecated since Java 9).
