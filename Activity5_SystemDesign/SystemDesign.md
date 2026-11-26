# Event-Driven System Design

**Author:** Don Gitonga

## System Name: Parking Garage Management System

---

## Part 1: Event Sources

List all components that can generate events:

1. **Entry Gate Ticket Dispenser / Vehicle Sensor** — Generates a vehicle-arrival / ticket-request event when a car pulls up to the entrance and requests entry.
2. **Payment Kiosk Terminal** — Generates a payment-submitted event when a driver inserts a ticket and pays the parking fee.
3. **Exit Gate Barrier Sensor / Ticket Reader** — Generates an exit-request event when a driver scans a validated ticket to leave the garage.
4. **Emergency Override Switch** — Generates an emergency-mode toggle event when an operator activates or clears emergency evacuation mode.
5. **Capacity / Occupancy Monitor** — Generates a garage-full or space-available state-change event whenever the last spot is taken or a full garage frees up a space.

---

## Part 2: Events

List all possible events in the system:

| Event Name | Source | Description |
| :--- | :--- | :--- |
| `VehicleEntryRequested` | Entry Gate Sensor / Button | Triggered when a vehicle arrives at the entrance gate requesting a parking ticket. |
| `PaymentProcessed` | Payment Kiosk Terminal | Triggered when a driver pays the parking fee ($5.00) at the kiosk to validate a ticket for exit. |
| `VehicleExitRequested` | Exit Gate Sensor / Button | Triggered when a vehicle reaches the exit gate to leave the garage. |
| `EmergencyOverrideToggled` | Emergency Override Switch | Triggered when an attendant activates or deactivates emergency override (keeps all gates open). |
| `GarageFullReached` | Capacity Monitor | Triggered when occupied spaces reach maximum garage capacity (e.g., 10 / 10 spaces). |

---

## Part 3: Event Handlers

For each event, describe what should happen:

| Event | Handler Action |
| :--- | :--- |
| `VehicleEntryRequested` | Check if spaces are available (and not in emergency lockdown). If open, increment occupied count, decrement available spaces, dispense a ticket, briefly raise the entry gate, update status display, and log the entry. If full, deny entry, display "GARAGE FULL", and log the rejection. |
| `PaymentProcessed` | Verify at least one unpaid parked vehicle exists. If so, increment the validated/paid ticket counter, add $5.00 to total revenue, update dashboard metrics, and log the payment confirmation. Otherwise, notify that no unpaid vehicles are parked. |
| `VehicleExitRequested` | Check if emergency override is active or if a validated paid ticket is available. If authorized, decrement occupied spaces (and paid tickets if normal mode), open the exit gate, update available space count, and log the exit. If unpaid, deny exit and prompt the driver to pay first. |
| `EmergencyOverrideToggled` | When armed, lock both entry and exit barriers open for rapid evacuation, highlight the status banner in red, disable normal entry ticketing, and log the emergency alert. When disarmed, restore normal gate operation and reset the banner color. |
| `GarageFullReached` | Switch the entrance signage and status indicator to "FULL" (red/orange warning), disable new ticket dispensing until a vehicle exits, and append a capacity alert to the event log. |

---

## Part 4: Event Flow Diagram

```text
+--------------------+     +--------------------+     +-------------------+
|   Driver / Staff   | --> |    Event Source    | --> |   Event Object    |
| (Button / Sensor)  |     | (JButton / Toggle) |     |  (ActionEvent)    |
+--------------------+     +--------------------+     +-------------------+
                                                                |
                                                                v
+--------------------+     +--------------------+     +-------------------+
|  Swing GUI Update  | <-- |   Event Handler    | <-- |    Event Queue    |
| (Labels / Log /    |     | (ActionListener)   |     |  & Event Loop     |
|  Banner Colors)    |     | Updates State      |     |  (Swing EDT)      |
+--------------------+     +--------------------+     +-------------------+
```

**Flow summary:**  
`User/Sensor Action -> Event Source -> ActionEvent Object -> Event Queue -> Event Loop (EDT) -> Registered ActionListener Handler -> State Update & GUI Repaint`

---

## Part 5: Potential Issues

What could go wrong with this system?

1. **Blocking the EDT during Payment Processing** — If a real credit card network call ran synchronously inside the payment `ActionListener`, the entire garage terminal UI would freeze and miss entry/exit sensor events. *Prevention:* Execute payment gateway I/O on a background worker thread (`SwingWorker` or `ExecutorService`) and post the payment confirmation UI update back via `SwingUtilities.invokeLater()`.
2. **Invalid State Transitions (Negative Spaces or Exiting Without Paying)** — Rapid or out-of-order clicks could allow occupied spaces to drop below zero, exceed capacity, or let vehicles exit without payment. *Prevention:* Enforce strict state guards inside every handler (e.g., `occupiedSpaces < MAX_CAPACITY`, `paidTickets > 0`) and dynamically update UI state feedback.
3. **Unbounded Event Log Memory Growth** — Over days or weeks of continuous garage operation, endlessly appending to a `JTextArea` event log would consume increasing heap memory. *Prevention:* Cap the in-memory log to the most recent *N* lines (e.g., 500 entries) and asynchronously archive older entries to a log file or database.
