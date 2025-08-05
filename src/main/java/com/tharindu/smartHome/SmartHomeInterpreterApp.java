package com.tharindu.smartHome;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class SmartHomeInterpreterApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CommandDialog().setVisible(true));
    }
}

class CommandDialog extends JDialog {
    private JTextArea logArea;
    CommandInterpreter interpreter;

    public CommandDialog() {
        setTitle("Smart Home Controller");
        setModal(true);
        setUndecorated(true);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        applyWindowShape();

        interpreter = new CommandInterpreter();

        initComponents();
        pack();
        setLocationRelativeTo(null);
    }

    private void applyWindowShape() {
        setBackground(new Color(0, 0, 0, 0));
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                Shape round = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30);
                setShape(round);
            }
        });
    }

    private void initComponents() {
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        content.setBackground(new Color(250, 250, 255));

        JLabel prompt = new JLabel("Select or enter a command:");
        content.add(prompt, BorderLayout.NORTH);

        // Predefined command suggestions
        String[] quickCommands = {
                "turn on kitchen light",
                "turn off bedroom fan",
                "increase temperature by 5",
                "decrease temperature by 3"
        };

        // Output area (log)
        logArea = new JTextArea(12, 30);
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(logArea);

        // Input panel with editable JComboBox
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBackground(new Color(250, 250, 255));
        JComboBox<String> commandBox = new JComboBox<>(quickCommands);
        commandBox.setEditable(true);
        commandBox.setPreferredSize(new Dimension(200, 30));

        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> {
            String input = ((JTextComponent) commandBox.getEditor().getEditorComponent()).getText();
            processCommand(input);
        });

        inputPanel.add(commandBox, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                inputPanel, scrollPane);
        split.setResizeWeight(0.2);
        split.setDividerSize(4);
        split.setBorder(null);

        content.add(split, BorderLayout.CENTER);

        // Close button panel
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250, 250, 255));
        bottom.add(closeBtn);
        content.add(bottom, BorderLayout.SOUTH);

        setContentPane(content);
    }


    private void processCommand(String input) {
        input = input.trim();
        if (input.isEmpty()) return;

        logArea.append("User: " + input + "\n");
        String result = interpreter.interpret(input);
        logArea.append("System: " + result + "\n\n");
    }
}

interface Expression {
    String interpret();
}

class TurnOnExpression implements Expression {
    String device;

    public TurnOnExpression(String device) {
        this.device = device;
    }

    @Override
    public String interpret() {
        String message = "Turning ON the " + device;
        System.out.println(message);
        return message;
    }
}

class TurnOffExpression implements Expression {
    String device;

    public TurnOffExpression(String device) {
        this.device = device;
    }

    @Override
    public String interpret() {
        String message = "Turning OFF the " + device;
        System.out.println(message);
        return message;
    }
}

class TemperatureExpression implements Expression {
    private final String action;
    private final int value;

    public TemperatureExpression(String action, int value) {
        this.action = action;
        this.value = value;
    }

    @Override
    public String interpret() {
        String message = (action.equals("increase") ? "Increasing" : "Decreasing")
                + " temperature by " + value + " degrees";
        System.out.println(message);
        return message;
    }
}

class CommandInterpreter {
    public String interpret(String input) {
        String lower = input.toLowerCase();
        try {
            if (lower.startsWith("turn on ")) {
                Expression expr = new TurnOnExpression(lower.substring(8).trim());
                return expr.interpret();
            }
            if (lower.startsWith("turn off ")) {
                Expression expr = new TurnOffExpression(lower.substring(9).trim());
                return expr.interpret();
            }
            if (lower.startsWith("increase temperature by ") || lower.startsWith("decrease temperature by ")) {
                String action = lower.startsWith("increase") ? "increase" : "decrease";
                int val = parseValue(lower);
                Expression expr = new TemperatureExpression(action, val);
                return expr.interpret();
            }
            String msg = "Unknown command: " + input;
            System.out.println(msg);
            return msg;
        } catch (Exception e) {
            String err = "Error parsing command: " + input;
            System.out.println(err);
            return err;
        }
    }

    private int parseValue(String text) {
        int idx = text.lastIndexOf("by ") + "by ".length();
        return Integer.parseInt(text.substring(idx).trim());
    }
}