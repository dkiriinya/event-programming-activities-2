# Limitations of `java.util.Observer` and `java.util.Observable`

## Limitation 1: Single Inheritance
**Explain:** Why is it a problem that `Observable` is a CLASS, not an INTERFACE?

**Your answer:** Java only supports single class inheritance (`extends` can only name one superclass). Because `Observable` is a concrete class rather than an interface, any class that extends `Observable` uses up its one inheritance slot and cannot extend another domain superclass (such as a `Sensor`, `Device`, or UI component). It also prevents you from creating a clean interface-based design or wrapping/decorating observable behavior flexibly.

## Limitation 2: Cannot Change the Notification Order
**Explain:** In what order are observers notified? Can you control this?

**Your answer:** The `Observable` specification leaves notification order unspecified (internally `Observable` uses a `Vector` and notifies in reverse registration order, which is an implementation detail subclasses cannot safely rely on or customize). You cannot enforce priority ordering, insertion ordering, or custom dispatch strategies without overriding internal behavior.

## Limitation 3: `setChanged()` is Confusing
**Explain:** Why must you call `setChanged()` before `notifyObservers()`?

**Your answer:** `Observable` maintains an internal `changed` boolean flag, and `notifyObservers()` does nothing unless that flag has been set to `true` via `setChanged()`. Because `setChanged()` is `protected`, only subclasses can invoke it (preventing composition/delegation), and it is very easy to forget to call it—causing `notifyObservers()` to silently fail with no error or warning.

## Limitation 4: Pull Model by Default
**Explain:** How does the observer get the data? Is this efficient?

**Your answer:** By default, `notifyObservers()` sends no typed payload (`arg` is `null`), so the observer receives only a generic `Observable` reference and an untyped `Object arg`. The observer must check `instanceof`, downcast to the concrete subject (`LegacyWeatherData`), and call getter methods (`getTemperature()`, `getHumidity()`) to pull the state. This introduces tight coupling to the concrete subject class, unsafe type casting, and extra method calls.

## Limitation 5: Deprecated Since Java 9
**Explain:** Why did Java deprecate these classes?

**Your answer:** Java deprecated `java.util.Observer` and `java.util.Observable` in Java 9 because the event model is too limited, lacks type safety (uses raw `Object`), forces class inheritance, does not provide rich event descriptions (only "something changed"), has weak concurrency/extensibility characteristics (synchronizing on the internal `Vector` without guaranteeing atomic state-plus-notification semantics), and is superseded by better alternatives such as `java.beans.PropertyChangeListener`, custom Observer interfaces, `java.util.concurrent.Flow`, and JavaFX properties/bindings.

---

## Step 4: Self-Check Answers

### 1. Why can't you extend another class if you already extend `Observable`?
Java enforces single inheritance for classes to avoid ambiguity (such as the diamond problem). Once a class declares `extends Observable`, the compiler will not allow it to extend any other superclass.

### 2. What is the difference between the push model and the pull model?
- **Push model:** The subject packages and passes the updated data directly as parameters to the observer's `update(...)` method (e.g., `update(temperature, humidity, pressure)` in Activity 1).
- **Pull model:** The subject simply notifies the observer that a change occurred (passing a reference to itself), and the observer calls getter methods on the subject to retrieve only the specific data it needs.

### 3. Why did Java deprecate these classes?
They were deprecated in Java 9 because they provide an inflexible, non-extensible, untyped API tied to class inheritance (`Observable` is a class), offer no rich event object describing what changed, and have largely been replaced by `PropertyChangeListener` (JavaBeans), custom typed Observer interfaces, reactive streams (`java.util.concurrent.Flow`), and JavaFX bindings.
