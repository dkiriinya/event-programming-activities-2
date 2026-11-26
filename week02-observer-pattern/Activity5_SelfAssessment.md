# Activity 5: Final Self-Assessment, Summary & Reflection

---

## Part 1: Self-Assessment Answers

### Learning Outcome 1: Design and Implement the Observer Pattern

#### 1. UML Diagram of the Observer Pattern
```mermaid
classDiagram
    class Subject {
        <<interface>>
        +registerObserver(o: Observer) void
        +removeObserver(o: Observer) void
        +notifyObservers() void
    }

    class Observer {
        <<interface>>
        +update(data) void
    }

    class ConcreteSubject {
        -observers: List~Observer~
        -state
        +registerObserver(o: Observer) void
        +removeObserver(o: Observer) void
        +notifyObservers() void
        +setState(newState) void
    }

    class ConcreteObserver {
        +update(data) void
    }

    Subject <|.. ConcreteSubject : implements
    Observer <|.. ConcreteObserver : implements
    Subject --> "*" Observer : notifies
    ConcreteObserver ..> ConcreteSubject : observes
```

#### 2. Java Code for a `Subject` Interface (From Memory)
```java
public interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}
```

#### 3. Why does the `Subject` need a list of observers?
The `Subject` maintains a collection (e.g., `List<Observer>`) so it can support a **one-to-many** relationship—keeping track of zero, one, or many subscribers dynamically at runtime and iterating over all of them to broadcast state changes without hardcoding any specific observer classes.

---

### Learning Outcome 2: Evaluate Legacy `java.util.Observer`

#### 4. List three problems with `java.util.Observable`.
1. **Single inheritance limitation:** `Observable` is a class rather than an interface, so a concrete subject extending it cannot extend any other superclass.
2. **Error-prone `setChanged()` requirement:** `setChanged()` is `protected` and must be called before `notifyObservers()`; forgetting it causes notifications to silently fail, and being `protected` prevents using `Observable` via composition.
3. **Lack of type safety and pull-model boilerplate:** `update(Observable o, Object arg)` passes untyped `Object` values and relies on observers casting `o` and calling getters, plus notification order is unspecified.

#### 5. Why was this API deprecated?
It was deprecated in Java 9 because it offers a minimal, non-extensible, untyped event model tied to class inheritance that does not describe what specifically changed and is not well-suited for modern concurrent or reactive applications. Better alternatives exist, such as `PropertyChangeListener`, custom Observer interfaces, `java.util.concurrent.Flow`, and JavaFX properties/bindings.

#### 6. What is the "pull model" and why is it harder to use?
In the **pull model**, the subject notifies observers only that a change happened (typically passing a reference to itself) without sending the actual changed values. Each observer must then inspect/cast the subject reference and call multiple getter methods to fetch the data it needs, which adds boilerplate, extra method calls, and coupling to the concrete subject's getters.

---

### Learning Outcome 3: Create a Custom Event Notification System

#### 7. What methods must a custom `Subject` interface provide?
1. `registerObserver(Observer o)` (or `addObserver`) — to subscribe an observer.
2. `removeObserver(Observer o)` — to unsubscribe an observer.
3. `notifyObservers()` — to inform all currently registered observers of a state change.

#### 8. How does the `Subject` notify all observers?
When its state changes (e.g., inside `setMeasurements(...)` or `setValue(...)`), the concrete subject calls `notifyObservers()`, which loops through its internal `observers` list and invokes each observer's callback method (such as `o.update(...)` or `o.onDataChanged(...)`).

#### 9. How do you prevent a memory leak when observers are no longer needed?
Explicitly unregister observers by calling `subject.removeObserver(observer)` when an observer's lifecycle ends (e.g., when a UI window or display is closed). Otherwise, the subject's `observers` list holds a strong reference to the unused observer, preventing Java's garbage collector from reclaiming it (the classic *lapsed listener problem*). In advanced cases, weak references can also be used where appropriate.

---

### Learning Outcome 4: Compare Different Mechanisms

#### 10. Name four event notification mechanisms in Java.
1. Custom Observer pattern (custom `Subject` and `Observer` interfaces)
2. Legacy `java.util.Observer` / `java.util.Observable`
3. `java.beans.PropertyChangeListener` (with `PropertyChangeSupport`)
4. JavaFX Properties and Bindings

#### 11. Which one is best for JavaFX?
**JavaFX Properties and Bindings** (reactive, strongly typed, low boilerplate, and natively integrated with JavaFX UI controls).

#### 12. Which one is deprecated?
**`java.util.Observer` and `java.util.Observable`** (deprecated since Java 9).

### Self-Score
**12 / 12** — Excellent! All four learning outcomes verified through working Java implementations and written analysis.

---

## Part 2: One-Page Summary of the Observer Pattern

### What the Observer Pattern Is
The **Observer pattern** is a behavioral design pattern that establishes a **one-to-many dependency** between objects so that when one object (the **Subject** or publisher) changes state, all of its dependent objects (**Observers** or subscribers) are notified and updated automatically.

### Core Structure and Roles
1. **Subject (Interface):** Declares the contract for attaching (`registerObserver`), detaching (`removeObserver`), and notifying (`notifyObservers`) observers.
2. **ConcreteSubject (Class):** Stores the observable state and maintains a collection of registered `Observer` references. Whenever its state changes, it triggers `notifyObservers()`.
3. **Observer (Interface):** Declares the notification callback method (e.g., `update(...)` or `onDataChanged(...)`) that the subject invokes.
4. **ConcreteObserver (Class):** Implements the `Observer` interface to react to updates in its own way—such as refreshing a UI label, recalculating statistics, updating a forecast, or writing to a log.

### Push vs. Pull Models
- **Push Model:** The subject sends the updated state directly as arguments to `update(...)`. Observers receive the exact data immediately without needing to query the subject, though all observers receive the same payload even if they only need part of it.
- **Pull Model:** The subject passes only a reference to itself, and observers call getter methods to pull only the fields they care about. This is flexible when subjects have large state, but requires extra method calls and often ties observers to the concrete subject's API.

### Why It Matters (Loose Coupling & Extensibility)
Without the Observer pattern, a data model must hold direct references to every display or consumer and explicitly call each one's methods whenever data changes. That creates **tight coupling**: adding, removing, or renaming a display forces modifications to the model and makes isolated unit testing difficult. With the Observer pattern, the subject knows *only* the `Observer` interface. New observers can be added or removed dynamically at runtime without changing a single line of subject code, directly upholding the **Open/Closed Principle**.

### Practical Considerations in Java
- **Avoid `java.util.Observer`/`Observable`:** Deprecated since Java 9 due to single inheritance (`Observable` is a class), `setChanged()` pitfalls, untyped `Object` arguments, and unspecified notification order.
- **Prevent Memory Leaks:** Always unregister observers via `removeObserver(...)` when they are no longer needed so the subject does not retain strong references to dead objects.
- **Choose the Right Java Tool:** Use a **Custom Observer** for clean, strongly typed plain-Java domain events; **JavaFX Properties/Bindings** for JavaFX UIs; and **`PropertyChangeListener` + `PropertyChangeSupport`** when working with JavaBeans or Swing components that need old-and-new property change notifications.

---

## Part 3: Final Reflection

The Observer pattern is a foundational behavioral design pattern that allows a subject to broadcast state changes to any number of dependent observers without knowing their concrete types, keeping components loosely coupled and easy to extend or test in isolation. It lies at the very heart of event-driven programming, because GUI toolkits, messaging systems, and reactive frameworks all rely on event sources notifying registered listeners whenever user actions or state updates occur. Through building the weather station, inspecting the deprecated `java.util.Observer` API, and refactoring a tightly coupled model, it became clear how strongly interface-based design protects core logic from UI changes. For my own plain Java projects, I would choose a **custom Observer interface** because it gives me full compile-time type safety, clean push-model payloads, and complete control over threading and notification order without inheritance constraints. If I am building a rich desktop user interface in JavaFX, however, I would choose **JavaFX Properties and Bindings** because they eliminate boilerplate and keep UI controls automatically synchronized with underlying model state.
