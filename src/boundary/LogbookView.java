package boundary;

import control.LogbookController;

import entity.Placement;
import entity.Logbook;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class LogbookView extends JPanel {

    private final Placement placement;
    private final LogbookController logbookController;

    private String selectedFilePath;

    private JLabel fileLabel;
    private JLabel statusLabel;

    public LogbookView(Placement placement, LogbookController logbookController) {

        this.placement = placement;
        this.logbookController = logbookController;

        setLayout(new BorderLayout(10, 10));

        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Title
        JLabel title = new JLabel("Upload Training Logbook");

        title.setFont(new Font("Arial", Font.BOLD, 22));

        add(title, BorderLayout.NORTH);

        // Main Panel
        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        centerPanel.add(Box.createVerticalStrut(40));

        JLabel instruction = new JLabel("Please select your logbook file.");

        instruction.setFont(new Font("Arial", Font.PLAIN, 16));

        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(instruction);

        centerPanel.add(Box.createVerticalStrut(20));

        fileLabel = new JLabel("No file selected");

        fileLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(fileLabel);

        centerPanel.add(Box.createVerticalStrut(25));

        JButton selectButton = new JButton("Select File");

        selectButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(selectButton);

        centerPanel.add(Box.createVerticalStrut(20));

        JButton uploadButton = new JButton("Upload Logbook");

        uploadButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(uploadButton);

        centerPanel.add(Box.createVerticalStrut(30));

        statusLabel = new JLabel("Upload Status: Waiting");

        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(statusLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Button Actions
        selectButton.addActionListener(e -> selectFile());

        uploadButton.addActionListener(e -> uploadLogbook());
    }

    // Select File
    public void selectFile() {

        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = fileChooser.getSelectedFile();

            selectedFilePath = file.getAbsolutePath();

            fileLabel.setText(file.getName());

            statusLabel.setText("Upload Status: File selected");
        }
    }

    // Upload Logbook
    public void uploadLogbook() {

        if (selectedFilePath == null) {

            displayUploadStatus("Please select a file first.");

            return;
        }

        Logbook logbook = logbookController.uploadLogbook(placement, selectedFilePath);

        if (logbook != null) {

            displayUploadStatus("Upload successful! Logbook ID: " + logbook.getLogbookID());

            JOptionPane.showMessageDialog(
                    this,
                    logbook.getLogbookDetails(),
                    "Upload Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            selectedFilePath = null;

            fileLabel.setText("No file selected");

        } else {

            displayUploadStatus("Upload failed. Check file format and placement status.");

            JOptionPane.showMessageDialog(this, "Please upload a valid PDF, DOC or DOCX file.");
        }
    }

    // Display Upload Status
    public void displayUploadStatus(String message) {

        statusLabel.setText("Upload Status: " + message);
    }
}
