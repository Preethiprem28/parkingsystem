import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Vehicle {
    String number, type, name, owner, date, time;

    Vehicle(String number, String type, String name, String owner, String date, String time) {
        this.number = number;
        this.type = type;
        this.name = name;
        this.owner = owner;
        this.date = date;
        this.time = time;
    }
}

public class ParkingSystem extends JFrame {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private int cars = 10, bikes = 10, bicycles = 10;

    private JTable table;
    private DefaultTableModel model;
    private JLabel spaceLabel;

    public ParkingSystem() {
        setTitle("Vehicle Parking Management System");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table for vehicle records
        String[] cols = {"Number", "Type", "Name", "Owner", "Date", "Time"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Control buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("Add Vehicle");
        JButton removeBtn = new JButton("Remove Vehicle");
        JButton historyBtn = new JButton("Parking History");
        JButton exitBtn = new JButton("Exit");
        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Parking space indicator
        spaceLabel = new JLabel(getSpaceStatus());
        spaceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(spaceLabel, BorderLayout.NORTH);

        // Button actions
        addBtn.addActionListener(e -> addVehicle());
        removeBtn.addActionListener(e -> removeVehicle());
        historyBtn.addActionListener(e -> showHistory());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private String getSpaceStatus() {
        return "Available Spaces → Cars: " + cars + " | Bikes: " + bikes + " | Bicycles: " + bicycles;
    }

    private void addVehicle() {
        JTextField numberField = new JTextField();
        String[] types = {"Car", "Bike", "Bicycle"};
        JComboBox<String> typeBox = new JComboBox<>(types);
        JTextField nameField = new JTextField();
        JTextField ownerField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField timeField = new JTextField();

        Object[] fields = {
                "Vehicle Number:", numberField,
                "Vehicle Type:", typeBox,
                "Vehicle Name:", nameField,
                "Owner Name:", ownerField,
                "Date (DD-MM-YYYY):", dateField,
                "Time (HH:MM:SS):", timeField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Vehicle", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String type = (String) typeBox.getSelectedItem();
            if (type.equals("Car") && cars <= 0 ||
                type.equals("Bike") && bikes <= 0 ||
                type.equals("Bicycle") && bicycles <= 0) {
                JOptionPane.showMessageDialog(this, "No space available for " + type);
                return;
            }

            Vehicle v = new Vehicle(numberField.getText(), type, nameField.getText(),
                    ownerField.getText(), dateField.getText(), timeField.getText());
            vehicles.add(v);
            model.addRow(new Object[]{v.number, v.type, v.name, v.owner, v.date, v.time});

            if (type.equals("Car")) cars--;
            else if (type.equals("Bike")) bikes--;
            else bicycles--;

            spaceLabel.setText(getSpaceStatus());
        }
    }

    private void removeVehicle() {
        String number = JOptionPane.showInputDialog(this, "Enter Vehicle Number to Remove:");
        if (number == null || number.isEmpty()) return;

        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).number.equalsIgnoreCase(number)) {
                String type = vehicles.get(i).type;
                vehicles.remove(i);
                model.removeRow(i);

                if (type.equals("Car")) cars++;
                else if (type.equals("Bike")) bikes++;
                else bicycles++;

                spaceLabel.setText(getSpaceStatus());
                JOptionPane.showMessageDialog(this, "Vehicle Removed Successfully!");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "No such vehicle found!");
    }

    private void showHistory() {
        StringBuilder sb = new StringBuilder("Parking History:\n");
        for (Vehicle v : vehicles) {
            sb.append(v.number).append(" - ").append(v.type).append(" - ").append(v.owner).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ParkingSystem().setVisible(true));
    }
}
