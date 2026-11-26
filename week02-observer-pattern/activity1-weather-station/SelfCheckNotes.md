# Activity 1: Weather Station — Self-Check Notes

### 1. What is the role of the `Subject` interface?
The `Subject` interface defines the standard contract that any observable publisher must implement: registering observers (`registerObserver`), unregistering observers (`removeObserver`), and broadcasting state changes (`notifyObservers`). This decouples the publisher abstraction from concrete implementations.

### 2. What happens if you call `notifyObservers()` without registering any observers?
Nothing breaks or throws an exception. Because `observers` is initialized as an empty `ArrayList<>()` in the `WeatherData` constructor, the enhanced `for` loop in `notifyObservers()` simply iterates zero times and exits cleanly without notifying anyone.

### 3. What is the difference between `registerObserver()` and `removeObserver()`?
- `registerObserver(Observer o)` adds an observer to the `observers` list so it will receive future `update(...)` notifications whenever the subject's state changes.
- `removeObserver(Observer o)` removes an observer from the `observers` list so it stops receiving notifications and can be garbage-collected if no longer needed.

### 4. Why is the `observers` list stored as an instance variable?
Each `WeatherData` instance needs its own persistent collection of subscribed observers across multiple method calls (`registerObserver`, `removeObserver`, and `notifyObservers`). If it were a local variable inside a method, the list would be destroyed as soon as the method returned; if it were `static`, all `WeatherData` instances would mistakenly share the same subscriber list.
