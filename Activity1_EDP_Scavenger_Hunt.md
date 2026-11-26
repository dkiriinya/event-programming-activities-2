# Activity 1: "Spot the Components" — Real-World EDP Scavenger Hunt

**Author:** Don Gitonga

## Completed EDP Components Table (8+ Systems)

| System | Event Source | Event | Listener | Handler / Action |
| :--- | :--- | :--- | :--- | :--- |
| **1. ATM Machine Operation** | Card slot | Card inserted | Card reader controller | Read card chip/magnetic strip and prompt for PIN |
| **1. ATM Machine Operation** | Keypad button | PIN digits entered & OK pressed | ATM authentication module | Verify PIN against bank server and display main menu |
| **1. ATM Machine Operation** | Cash dispenser | Cash removed from tray | Dispensing optical sensor | Close shutter, print receipt, and end transaction |
| **2. Microwave Oven Use** | Start button | Button pressed | Microwave microcontroller | Engage magnetron, turn on interior light, start turntable & countdown timer |
| **2. Microwave Oven Use** | Countdown timer | Timer reaches 00:00 | Timer interrupt listener | Shut off magnetron, stop turntable, and sound completion beep |
| **2. Microwave Oven Use** | Door latch | Door opened mid-cycle | Safety interlock switch | Immediately cut power to magnetron and pause countdown |
| **3. Traffic Light System** | Cycle timer | Green phase duration elapsed | Traffic signal controller | Transition signal from green to yellow, then red |
| **3. Traffic Light System** | Pedestrian crosswalk button | Button pressed | Intersection control unit | Queue a "Walk" signal for the next safe phase |
| **3. Traffic Light System** | Road induction loop sensor | Vehicle detected waiting | Signal timing controller | Trigger phase change to green for the waiting lane |
| **4. Video Game Gameplay** | Keyboard / game controller | Jump key pressed | Input listener (`KeyListener`) | Apply upward velocity to player character and play jump sound |
| **4. Video Game Gameplay** | Game physics engine | Player hitbox intersects enemy | Collision listener | Deduct player health, trigger invulnerability frames, update HUD |
| **5. Elevator Operation** | Hallway call button | Up/Down button pressed | Elevator dispatch controller | Illuminate button and schedule nearest available car to that floor |
| **5. Elevator Operation** | Door infrared beam | Obstruction detected in doorway | Door safety sensor listener | Halt closing motor and immediately reopen doors |
| **5. Elevator Operation** | Floor arrival sensor | Car reaches target floor | Elevator motor controller | Stop motor, align cab level, chime, and open doors |
| **6. Smartphone Touchscreen** *(Daily Life)* | Capacitive display | Finger swipe/tap gesture | OS touch event dispatcher | Scroll feed, open app, or trigger button click animation |
| **6. Smartphone Touchscreen** *(Daily Life)* | Battery monitor | Battery drops below 15% | Power management service | Display low-battery alert and prompt to enable battery saver |
| **7. Online Shopping Website** *(Daily Life)* | "Add to Cart" button | Mouse click event | Cart JavaScript event listener | Add item to cart state, update badge count, and save session |
| **7. Online Shopping Website** *(Daily Life)* | Search input box | Text typed / Enter pressed | Search input listener | Query product catalog API and render matching results |
| **8. Supermarket Self-Checkout** *(Daily Life)* | Barcode scanner | Barcode read | POS scanner listener | Look up SKU price, add item to receipt list, and play beep |
| **8. Supermarket Self-Checkout** *(Daily Life)* | Bagging area scale | Unexpected weight change | Weight sensor listener | Pause checkout and display "Unexpected item in bagging area" |

---

## Step 4: Self-Check Answers

### 1. What is the difference between an event source and an event listener?
An **event source** is the component, hardware device, or object that detects an occurrence (such as a user action, sensor reading, or timer expiration) and generates/fires an event object (e.g., a `JButton` or an ATM keypad). An **event listener** is an object that registers with the event source to "watch" or wait for that specific event to happen, and receives notification when the event occurs so its handler can execute a response.

### 2. Can one event source have multiple listeners? Give an example.
**Yes.** A single event source can maintain a list of registered listeners and notify all of them when an event occurs.  
*Example:* When a user clicks a **"Submit Order"** button on an e-commerce app, one listener can send the order to the backend payment API, a second listener can disable the button to prevent duplicate submissions, and a third listener can record an analytics event.

### 3. Can one listener handle events from multiple sources? Give an example.
**Yes.** A single listener instance can be attached to multiple event sources and inspect the event object (such as `e.getSource()` or `e.getActionCommand()` in Java Swing) to determine which source triggered the event.  
*Example:* In a calculator GUI, one shared `ActionListener` can be attached to all ten digit buttons (`0`–`9`), reading the clicked button's text label and appending that digit to the display. Similarly, in a home security system, one central alarm listener monitors multiple door and window sensors.
