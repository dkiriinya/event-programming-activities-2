import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Week 1 Activity 5 - Event-driven Parking Garage Management System prototype.
 *
 * @author Don Gitonga
 */
public class ParkingGaragePrototype extends JFrame {

    private static final int MAX_CAPACITY = 10;
    private static final double PARKING_FEE = 5.00;

    private int occupiedSpaces = 0;
    private int paidTickets = 0;
    private double totalRevenue = 0.0;

    private JLabel statusBanner;
    private JLabel spacesLabel;
    private JLabel paidLabel;
    private JLabel revenueLabel;
    private JTextArea eventLog;

    private JButton entryButton;
    private JButton payButton;
    private JButton exitButton;
    private JToggleButton emergencyToggle;

    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

    public ParkingGaragePrototype() {
        setTitle("Parking Garage Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // NORTH: Status Banner + State Dashboard
        JPanel headerPanel = new JPanel(new BorderLayout(5, 5));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        statusBanner = new JLabel("GARAGE OPEN — Gates Ready", SwingConstants.CENTER);
        statusBanner.setFont(new Font("Arial", Font.BOLD, 16));
        statusBanner.setOpaque(true);
        statusBanner.setBackground(new Color(220, 245, 220));
        statusBanner.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        headerPanel.add(statusBanner, BorderLayout.NORTH);

        JPanel metricsPanel = new JPanel(new GridLayout(1, 3, 8, 5));
        spacesLabel = new JLabel("", SwingConstants.CENTER);
        paidLabel = new JLabel("", SwingConstants.CENTER);
        revenueLabel = new JLabel("", SwingConstants.CENTER);
        Font metricFont = new Font("Arial", Font.PLAIN, 13);
        spacesLabel.setFont(metricFont);
        paidLabel.setFont(metricFont);
        revenueLabel.setFont(metricFont);
        metricsPanel.add(spacesLabel);
        metricsPanel.add(paidLabel);
        metricsPanel.add(revenueLabel);
        headerPanel.add(metricsPanel, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);

        // CENTER: Scrollable Event Log
        eventLog = new JTextArea(12, 42);
        eventLog.setEditable(false);
        eventLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(eventLog);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Live Event Log"));
        add(scrollPane, BorderLayout.CENTER);

        // SOUTH: Interactive Controls Panel (4 distinct event handlers)
        JPanel controlPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        entryButton = new JButton("1. Vehicle Entry (Issue Ticket)");
        payButton = new JButton("2. Pay Ticket ($5.00)");
        exitButton = new JButton("3. Vehicle Exit (Scan Ticket)");
        emergencyToggle = new JToggleButton("4. Emergency Override: OFF");

        // Handler 1: Entry Gate Event
        entryButton.addActionListener(e -> handleVehicleEntry());

        // Handler 2: Payment Kiosk Event
        payButton.addActionListener(e -> handlePayment());

        // Handler 3: Exit Gate Event
        exitButton.addActionListener(e -> handleVehicleExit());

        // Handler 4: Emergency Override Toggle Event
        emergencyToggle.addActionListener(e -> handleEmergencyOverride());

        controlPanel.add(entryButton);
        controlPanel.add(payButton);
        controlPanel.add(exitButton);
        controlPanel.add(emergencyToggle);

        add(controlPanel, BorderLayout.SOUTH);

        updateDisplay();
        logEvent("System initialized. Capacity: " + MAX_CAPACITY + " spaces.");

        setSize(560, 460);
        setLocationRelativeTo(null);
    }

    private void handleVehicleEntry() {
        if (emergencyToggle.isSelected()) {
            logEvent("ENTRY BLOCKED — Emergency override active. Evacuation in progress.");
            return;
        }
        if (occupiedSpaces >= MAX_CAPACITY) {
            logEvent("ENTRY DENIED — Garage is FULL (" + occupiedSpaces + "/" + MAX_CAPACITY + ").");
            statusBanner.setText("GARAGE FULL — Entry Denied");
            statusBanner.setBackground(new Color(255, 220, 180));
            return;
        }

        occupiedSpaces++;
        logEvent("Vehicle entered. Ticket issued. Spaces available: " + (MAX_CAPACITY - occupiedSpaces));
        updateDisplay();
    }

    private void handlePayment() {
        int unpaidVehicles = occupiedSpaces - paidTickets;
        if (unpaidVehicles <= 0) {
            logEvent("PAYMENT IGNORED — No unpaid vehicles currently parked.");
            return;
        }

        paidTickets++;
        totalRevenue += PARKING_FEE;
        logEvent(String.format("Payment received ($%.2f). Validated tickets ready for exit: %d",
                PARKING_FEE, paidTickets));
        updateDisplay();
    }

    private void handleVehicleExit() {
        if (occupiedSpaces <= 0) {
            logEvent("EXIT IGNORED — Garage is already empty.");
            return;
        }

        if (emergencyToggle.isSelected()) {
            occupiedSpaces--;
            if (paidTickets > occupiedSpaces) {
                paidTickets = occupiedSpaces;
            }
            logEvent("EMERGENCY EXIT — Vehicle exited freely. Remaining vehicles: " + occupiedSpaces);
            updateDisplay();
            return;
        }

        if (paidTickets <= 0) {
            logEvent("EXIT DENIED — Unpaid ticket. Driver must pay at kiosk first.");
            statusBanner.setText("EXIT DENIED — Payment Required");
            statusBanner.setBackground(new Color(255, 235, 170));
            return;
        }

        occupiedSpaces--;
        paidTickets--;
        logEvent("Vehicle exited with validated ticket. Spaces available: " + (MAX_CAPACITY - occupiedSpaces));
        updateDisplay();
    }

    private void handleEmergencyOverride() {
        if (emergencyToggle.isSelected()) {
            emergencyToggle.setText("4. Emergency Override: ACTIVE");
            logEvent("ALERT! Emergency Override ACTIVATED — Exit gates locked open!");
        } else {
            emergencyToggle.setText("4. Emergency Override: OFF");
            logEvent("Emergency Override cleared — Normal gate operations resumed.");
        }
        updateDisplay();
    }

    private void updateDisplay() {
        int available = MAX_CAPACITY - occupiedSpaces;
        spacesLabel.setText("Available: " + available + " / " + MAX_CAPACITY);
        paidLabel.setText("Paid Tickets: " + paidTickets);
        revenueLabel.setText(String.format("Revenue: $%.2f", totalRevenue));

        if (emergencyToggle.isSelected()) {
            statusBanner.setText("EMERGENCY OVERRIDE — All Exit Gates Open!");
            statusBanner.setBackground(new Color(255, 150, 150));
        } else if (occupiedSpaces >= MAX_CAPACITY) {
            statusBanner.setText("GARAGE FULL — 0 Spaces Available");
            statusBanner.setBackground(new Color(255, 210, 160));
        } else {
            statusBanner.setText("GARAGE OPEN — " + available + " Spaces Available");
            statusBanner.setBackground(new Color(220, 245, 220));
        }
    }

    private void logEvent(String message) {
        String timestamp = timeFormat.format(new Date());
        eventLog.append("[" + timestamp + "] " + message + "\n");
        eventLog.setCaretPosition(eventLog.getDocument().getLength());
    }

    public static void main(String[] args) {
        // Proper EDT usage for Swing startup
        SwingUtilities.invokeLater(() -> {
            new ParkingGaragePrototype().setVisible(true);
        });
    }
}
