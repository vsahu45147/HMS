package HOSPITALS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

class PatientsPanel extends JPanel {
    private Connection connection;
    private JTable table;
    private DefaultTableModel model;

    public PatientsPanel(Connection connection) {
        this.connection = connection;
        setLayout(new BorderLayout());

        // Table for displaying patients
        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load patient data
        loadPatients();

        // Add patient form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2));

        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JFormattedTextField dobField = new JFormattedTextField(new java.text.SimpleDateFormat("yyyy-MM-dd"));

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Date of Birth:"));
        formPanel.add(dobField);

        JButton addButton = new JButton("Add Patient");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addPatient(nameField.getText(), addressField.getText(), phoneField.getText(), emailField.getText(),
                        dobField.getText());
            }
        });

        formPanel.add(addButton);

        add(formPanel, BorderLayout.SOUTH);
    }

    private void loadPatients() {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[] { "ID", "Name", "Address", "Phone", "Email", "Date of Birth" });

        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM Patients")) {
            while (resultSet.next()) {
                model.addRow(new Object[] {
                        resultSet.getInt("patient_id"),
                        resultSet.getString("name"),
                        resultSet.getString("address"),
                        resultSet.getString("phone"),
                        resultSet.getString("email"),
                        resultSet.getDate("date_of_birth")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addPatient(String name, String address, String phone, String email, String dob) {
        try (PreparedStatement preparedStatement = connection.prepareStatement(
                "INSERT INTO Patients (name, address, phone, email, date_of_birth) VALUES (?, ?, ?, ?, ?)")) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, address);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, email);
            preparedStatement.setDate(5, Date.valueOf(dob));
            preparedStatement.executeUpdate();
            loadPatients();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void setModel(DefaultTableModel model) {
        this.model = model;
    }
}

class DoctorsPanel extends JPanel {
    private Connection connection;
    private JTable table;
    private DefaultTableModel model;

    public DoctorsPanel(Connection connection) {
        this.connection = connection;
        setLayout(new BorderLayout());

        // Table for displaying doctors
        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load doctor data
        loadDoctors();

        // Add doctor form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 2));

        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Specialization:"));
        formPanel.add(specializationField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        JButton addButton = new JButton("Add Doctor");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDoctor(nameField.getText(), specializationField.getText(), phoneField.getText(),
                        emailField.getText());
            }
        });

        formPanel.add(addButton);

        add(formPanel, BorderLayout.SOUTH);
    }

    private void loadDoctors() {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[] { "ID", "Name", "Specialization", "Phone", "Email" });

        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM Doctors")) {
            while (resultSet.next()) {
                model.addRow(new Object[] {
                        resultSet.getInt("doctor_id"),
                        resultSet.getString("name"),
                        resultSet.getString("specialization"),
                        resultSet.getString("phone"),
                        resultSet.getString("email")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addDoctor(String name, String specialization, String phone, String email) {
        try (PreparedStatement preparedStatement = connection
                .prepareStatement("INSERT INTO Doctors (name, specialization, phone, email) VALUES (?, ?, ?, ?)")) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, specialization);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, email);
            preparedStatement.executeUpdate();
            loadDoctors();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void setModel(DefaultTableModel model) {
        this.model = model;
    }
}

class MedicationsPanel extends JPanel {
    private Connection connection;
    private JTable table;
    private DefaultTableModel model;

    public MedicationsPanel(Connection connection) {
        this.connection = connection;
        setLayout(new BorderLayout());

        // Table for displaying medications
        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load medication data
        loadMedications();

        // Add medication form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2));

        JTextField nameField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);
        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);

        JButton addButton = new JButton("Add Medication");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addMedication(nameField.getText(), descriptionField.getText(), Double.parseDouble(priceField.getText()),
                        Integer.parseInt(quantityField.getText()));
            }
        });

        formPanel.add(addButton);

        add(formPanel, BorderLayout.SOUTH);
    }

    private void loadMedications() {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[] { "ID", "Name", "Description", "Price", "Quantity" });

        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM Medications")) {
            while (resultSet.next()) {
                model.addRow(new Object[] {
                        resultSet.getInt("medication_id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("quantity")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addMedication(String name, String description, double price, int quantity) {
        try (PreparedStatement preparedStatement = connection
                .prepareStatement("INSERT INTO Medications (name, description, price, quantity) VALUES (?, ?, ?, ?)")) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, description);
            preparedStatement.setDouble(3, price);
            preparedStatement.setInt(4, quantity);
            preparedStatement.executeUpdate();
            loadMedications();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void setModel(DefaultTableModel model) {
        this.model = model;
    }
}

class PrescriptionsPanel extends JPanel {
    private Connection connection;
    private JTable table;
    private DefaultTableModel model;

    public PrescriptionsPanel(Connection connection) {
        this.connection = connection;
        setLayout(new BorderLayout());

        // Table for displaying prescriptions
        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load prescription data
        loadPrescriptions();

        // Add prescription form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2));

        JTextField patientIdField = new JTextField();
        JTextField doctorIdField = new JTextField();
        JFormattedTextField dateField = new JFormattedTextField(new java.text.SimpleDateFormat("yyyy-MM-dd"));

        formPanel.add(new JLabel("Patient ID:"));
        formPanel.add(patientIdField);
        formPanel.add(new JLabel("Doctor ID:"));
        formPanel.add(doctorIdField);
        formPanel.add(new JLabel("Date:"));
        formPanel.add(dateField);

        JButton addButton = new JButton("Add Prescription");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addPrescription(Integer.parseInt(patientIdField.getText()), Integer.parseInt(doctorIdField.getText()),
                        dateField.getText());
            }
        });

        formPanel.add(addButton);

        add(formPanel, BorderLayout.SOUTH);
    }

    private void loadPrescriptions() {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[] { "ID", "Patient ID", "Doctor ID", "Date" });

        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM Prescriptions")) {
            while (resultSet.next()) {
                model.addRow(new Object[] {
                        resultSet.getInt("prescription_id"),
                        resultSet.getInt("patient_id"),
                        resultSet.getInt("doctor_id"),
                        resultSet.getDate("date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addPrescription(int patientId, int doctorId, String date) {
        try (PreparedStatement preparedStatement = connection
                .prepareStatement("INSERT INTO Prescriptions (patient_id, doctor_id, date) VALUES (?, ?, ?)")) {
            preparedStatement.setInt(1, patientId);
            preparedStatement.setInt(2, doctorId);
            preparedStatement.setDate(3, Date.valueOf(date));
            preparedStatement.executeUpdate();
            loadPrescriptions();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void setModel(DefaultTableModel model) {
        this.model = model;
    }
}

class HospitalManagementSystem extends JFrame {
    private Connection connection;

    public HospitalManagementSystem() throws Exception {
        // Establish database connection
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitals", "root", "viswa@123klr");
        } catch (SQLException e) {
            e.printStackTrace();
            System.exit(1); // Exit application if connection fails
        }

        // Create the main frame
        setTitle("Hospitals Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout for the frame
        setLayout(new BorderLayout());

        // Add components
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.add("Patients", new PatientsPanel(connection));
        tabbedPane.add("Doctors", new DoctorsPanel(connection));
        tabbedPane.add("Medications", new MedicationsPanel(connection));
        tabbedPane.add("Prescriptions", new PrescriptionsPanel(connection));
        add(tabbedPane, BorderLayout.CENTER);

        // Make the frame visible
        setVisible(true);
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

}
