package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import logic.AlarmManager;
import logic.TimeUpdater;

public class ClockWindow extends JFrame {
    public ClockWindow() {
        setTitle("Digital Alarm Clock");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel timeLabel = new JLabel("00:00:00");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        add(timeLabel);

        JButton addAlarmBtn = new JButton("Add Alarm");
        JButton viewAlarmBtn = new JButton("View Alarms");
        add(addAlarmBtn);
        add(viewAlarmBtn);

        AlarmManager alarmManager = new AlarmManager(this);
        TimeUpdater updater = new TimeUpdater(timeLabel, alarmManager);
        updater.start();

        addAlarmBtn.addActionListener(e -> {
            String time = JOptionPane.showInputDialog(this, "Enter alarm time (HH:mm):");
            if (time != null) alarmManager.addAlarm(time);
        });

        viewAlarmBtn.addActionListener(e -> alarmManager.showAlarms());

        setVisible(true);
    }
}