# Activity 3: Refactoring a Tightly-Coupled System — Notes

## Step 2: Identifying the Coupling Problem

### 1. What happens if we want to add a third display class? Do we have to modify `DataModel`?
Yes. In `TightlyCoupledSystem`, `DataModel.setValue(int)` directly instantiates and calls `LabelDisplay` and `BarChartDisplay`. To add a third display (such as `TextLogger`), we must open and edit `DataModel` directly—violating the Open/Closed Principle (open for extension, closed for modification) and risking regressions in the model every time a UI view changes.

### 2. What happens if `LabelDisplay` is deleted or renamed?
`DataModel` will immediately fail to compile because it directly depends on the concrete `LabelDisplay` class name and its specific `showValue(int)` method. Any change to a display class forces edits to `DataModel`.

### 3. Can we easily test `DataModel` in isolation?
No. Calling `model.setValue(...)` always constructs and invokes `LabelDisplay` and `BarChartDisplay` with their side effects. You cannot run a pure unit test of `DataModel` without those concrete display classes existing and executing, nor can you easily plug in a mock/spy observer to assert notifications.

---

## Step 4: Comparison — Tightly Coupled vs. Observer Pattern

| Aspect | Tightly Coupled | Observer Pattern |
| :--- | :--- | :--- |
| **Adding a new display** | Modify `DataModel` directly (recompiling and retesting core model logic) | Just create a new class implementing `DataObserver` and register it with `addObserver(...)` |
| **Testing `DataModel` in isolation** | Hard — it directly instantiates and requires concrete display classes | Easy — `DataModel` works with zero observers or a lightweight mock/lambda `DataObserver` |
| **Removing a display** | Modify `DataModel` to delete the reference/call | Just don't register it (or call `removeObserver(...)` at runtime) |
| **Renaming or changing a display** | Breaks compilation in `DataModel` | Zero impact on `DataModel`, which only depends on the `DataObserver` interface |
| **Runtime flexibility** | Fixed at compile time | Dynamic — displays can subscribe and unsubscribe on the fly |
