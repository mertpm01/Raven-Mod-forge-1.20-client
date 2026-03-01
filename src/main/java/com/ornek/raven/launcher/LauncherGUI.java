package com.ornek.raven.launcher;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class LauncherGUI extends JFrame {
    private JTextArea logArea;
    private JButton buildButton;
    private JButton runButton;
    private JButton buildAndRunButton;
    private JProgressBar progressBar;
    private JLabel statusLabel;

    public LauncherGUI() {
        setTitle("Raven Client Launcher");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(26, 26, 46));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(15, 15, 30));
        headerPanel.setPreferredSize(new Dimension(600, 80));

        JLabel titleLabel = new JLabel("RAVEN CLIENT");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(0, 255, 255));
        headerPanel.add(titleLabel);

        JLabel versionLabel = new JLabel("Minecraft 1.20.1 - Forge 47.1.0");
        versionLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        versionLabel.setForeground(new Color(200, 200, 200));
        headerPanel.add(versionLabel);

        add(headerPanel, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        buttonPanel.setBackground(new Color(26, 26, 46));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buildButton = createStyledButton("Build", new Color(255, 68, 68));
        runButton = createStyledButton("Run Client", new Color(68, 255, 68));
        buildAndRunButton = createStyledButton("Build & Run", new Color(0, 191, 255));

        buttonPanel.add(buildButton);
        buttonPanel.add(runButton);
        buttonPanel.add(buildAndRunButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Log Panel
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBackground(new Color(26, 26, 46));
        logPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(15, 15, 30));
        logArea.setForeground(new Color(0, 255, 0));
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setPreferredSize(new Dimension(580, 200));
        logPanel.add(scrollPane, BorderLayout.CENTER);

        add(logPanel, BorderLayout.SOUTH);

        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout(5, 5));
        statusPanel.setBackground(new Color(26, 26, 46));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        statusLabel = new JLabel("Ready to launch");
        statusLabel.setForeground(new Color(200, 200, 200));
        statusPanel.add(statusLabel, BorderLayout.WEST);

        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0, 255, 255));
        progressBar.setBackground(new Color(15, 15, 30));
        statusPanel.add(progressBar, BorderLayout.CENTER);

        add(statusPanel, BorderLayout.PAGE_END);

        // Button Actions
        buildButton.addActionListener(e -> executeBuild());
        runButton.addActionListener(e -> executeRun());
        buildAndRunButton.addActionListener(e -> executeBuildAndRun());
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

        return button;
    }

    private void executeBuild() {
        new Thread(() -> {
            setButtonsEnabled(false);
            statusLabel.setText("Building...");
            progressBar.setIndeterminate(true);
            logArea.setText("");

            try {
                executeGradleCommand("gradlew.bat", "build");
                statusLabel.setText("Build completed!");
                JOptionPane.showMessageDialog(this, "Build successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                statusLabel.setText("Build failed!");
                JOptionPane.showMessageDialog(this, "Build failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                progressBar.setIndeterminate(false);
                progressBar.setValue(0);
                setButtonsEnabled(true);
            }
        }).start();
    }

    private void executeRun() {
        new Thread(() -> {
            setButtonsEnabled(false);
            statusLabel.setText("Starting Minecraft...");
            progressBar.setIndeterminate(true);
            logArea.setText("");

            try {
                executeGradleCommand("gradlew.bat", "runClient");
                statusLabel.setText("Minecraft closed");
            } catch (Exception e) {
                statusLabel.setText("Failed to start!");
                JOptionPane.showMessageDialog(this, "Failed to start: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                progressBar.setIndeterminate(false);
                progressBar.setValue(0);
                setButtonsEnabled(true);
            }
        }).start();
    }

    private void executeBuildAndRun() {
        new Thread(() -> {
            setButtonsEnabled(false);
            statusLabel.setText("Building...");
            progressBar.setIndeterminate(true);
            logArea.setText("");

            try {
                executeGradleCommand("gradlew.bat", "build");
                statusLabel.setText("Starting Minecraft...");
                executeGradleCommand("gradlew.bat", "runClient");
                statusLabel.setText("Minecraft closed");
            } catch (Exception e) {
                statusLabel.setText("Failed!");
                JOptionPane.showMessageDialog(this, "Failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                progressBar.setIndeterminate(false);
                progressBar.setValue(0);
                setButtonsEnabled(true);
            }
        }).start();
    }

    private void executeGradleCommand(String gradleWrapper, String command) throws Exception {
        File projectDir = new File(System.getProperty("user.dir"));

        ProcessBuilder processBuilder = new ProcessBuilder(gradleWrapper, command);
        processBuilder.directory(projectDir);
        processBuilder.redirectErrorStream(true);

        Process process = processBuilder.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;

        while ((line = reader.readLine()) != null) {
            final String logLine = line;
            SwingUtilities.invokeLater(() -> {
                logArea.append(logLine + "\n");
                logArea.setCaretPosition(logArea.getDocument().getLength());
            });
        }

        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new Exception("Process exited with code " + exitCode);
        }
    }

    private void setButtonsEnabled(boolean enabled) {
        buildButton.setEnabled(enabled);
        runButton.setEnabled(enabled);
        buildAndRunButton.setEnabled(enabled);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(LauncherGUI::new);
    }
}