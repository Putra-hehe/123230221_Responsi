package view;

import controller.CandidateController;
import model.Candidate;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class CandidateView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField writingField;
    private JTextField codingField;
    private JTextField interviewField;
    private JComboBox<String> pathComboBox;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    private CandidateController controller;
    private int selectedId = -1;

    public CandidateView() {
        controller = new CandidateController();

        setTitle("Sistem Rekrutmen PT. OOP");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        loadTable();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"}, 0
        );

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JLabel nameLabel = new JLabel("Name");
        JLabel pathLabel = new JLabel("Path");
        JLabel writingLabel = new JLabel("Writing");
        JLabel codingLabel = new JLabel("Coding");
        JLabel interviewLabel = new JLabel("Interview");

        nameField = new JTextField();
        writingField = new JTextField();
        codingField = new JTextField();
        interviewField = new JTextField();

        pathComboBox = new JComboBox<>(new String[]{"Android Dev", "Web Dev"});

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        JPanel formPanel = new JPanel(new GridLayout(12, 1, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(pathLabel);
        formPanel.add(pathComboBox);
        formPanel.add(writingLabel);
        formPanel.add(writingField);
        formPanel.add(codingLabel);
        formPanel.add(codingField);
        formPanel.add(interviewLabel);
        formPanel.add(interviewField);
        formPanel.add(addButton);
        formPanel.add(updateButton);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(formPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();

            if (row >= 0) {
                selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                pathComboBox.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                writingField.setText(tableModel.getValueAt(row, 3).toString());
                codingField.setText(tableModel.getValueAt(row, 4).toString());
                interviewField.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        addButton.addActionListener(e -> addData());
        updateButton.addActionListener(e -> updateData());
        deleteButton.addActionListener(e -> deleteData());
        clearButton.addActionListener(e -> clearForm());
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            List<Candidate> candidates = controller.getAllCandidates();

            for (Candidate c : candidates) {
                tableModel.addRow(new Object[]{
                        c.getId(),
                        c.getName(),
                        c.getPath(),
                        c.getWriting(),
                        c.getCoding(),
                        c.getInterview(),
                        String.format("%.2f", c.hitungScore()),
                        c.getStatus()
                });
            }
        } catch (SQLException e) {
            showError("Gagal mengambil data: " + e.getMessage());
        }
    }

    private void addData() {
        try {
            String name = nameField.getText().trim();
            String path = pathComboBox.getSelectedItem().toString();
            double writing = parseScore(writingField.getText());
            double coding = parseScore(codingField.getText());
            double interview = parseScore(interviewField.getText());

            if (name.isEmpty()) {
                showError("Nama tidak boleh kosong.");
                return;
            }

            validateScores(writing, coding, interview);
            controller.addCandidate(name, path, writing, coding, interview);

            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
            loadTable();
            clearForm();

        } catch (NumberFormatException e) {
            showError("Nilai harus berupa angka.");
        } catch (IllegalArgumentException | SQLException e) {
            showError(e.getMessage());
        }
    }

    private void updateData() {
        try {
            if (selectedId == -1) {
                showError("Pilih data yang ingin diupdate.");
                return;
            }

            String name = nameField.getText().trim();
            String path = pathComboBox.getSelectedItem().toString();
            double writing = parseScore(writingField.getText());
            double coding = parseScore(codingField.getText());
            double interview = parseScore(interviewField.getText());

            if (name.isEmpty()) {
                showError("Nama tidak boleh kosong.");
                return;
            }

            validateScores(writing, coding, interview);
            controller.updateCandidate(selectedId, name, path, writing, coding, interview);

            JOptionPane.showMessageDialog(this, "Data berhasil diupdate.");
            loadTable();
            clearForm();

        } catch (NumberFormatException e) {
            showError("Nilai harus berupa angka.");
        } catch (IllegalArgumentException | SQLException e) {
            showError(e.getMessage());
        }
    }

    private void deleteData() {
        try {
            if (selectedId == -1) {
                showError("Pilih data yang ingin dihapus.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Yakin ingin menghapus data ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                controller.deleteCandidate(selectedId);
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                loadTable();
                clearForm();
            }

        } catch (SQLException e) {
            showError("Gagal menghapus data: " + e.getMessage());
        }
    }

    private double parseScore(String input) {
        return Double.parseDouble(input.trim());
    }

    private void validateScores(double writing, double coding, double interview) {
        if (!controller.isValidScore(writing)
                || !controller.isValidScore(coding)
                || !controller.isValidScore(interview)) {
            throw new IllegalArgumentException("Nilai harus berada dalam rentang 0 sampai 100.");
        }
    }

    private void clearForm() {
        selectedId = -1;
        nameField.setText("");
        writingField.setText("");
        codingField.setText("");
        interviewField.setText("");
        pathComboBox.setSelectedIndex(0);
        table.clearSelection();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
