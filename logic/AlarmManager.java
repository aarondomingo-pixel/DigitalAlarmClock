package logic;

import sound.AlarmSound;
import data.FileHandler;

import javax.swing.*;
import java.util.*;

public class AlarmManager {
    private java.util.List<String> alarms;
    private FileHandler fileHandler;
    private JFrame parent;
    private String lastTriggeredTime = "";

    public AlarmManager(JFrame parent) {
        this.parent = parent;
        this.fileHandler = new FileHandler();
        this.alarms = fileHandler.loadAlarms();
    }

    // Add a new alarm
    public void addAlarm(String time) {
        if (!alarms.contains(time)) {
            alarms.add(time);
            fileHandler.saveAlarms(alarms);
            JOptionPane.showMessageDialog(parent, "Alarm added for " + time);
        } else {
            JOptionPane.showMessageDialog(parent, "Alarm already exists for " + time);
        }
    }

    // Show all alarms
    public void showAlarms() {
        if (alarms.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "No alarms set.");
        } else {
            JOptionPane.showMessageDialog(parent, "Current alarms:\n" + String.join("\n", alarms));
        }
    }

    // Check if the current time matches any alarm
    public void checkAlarms(String currentTime) {
        if (currentTime.equals(lastTriggeredTime)) return; // prevent repeating in same minute

        for (String alarm : alarms) {
            if (alarm.equals(currentTime)) {
                // Play sound
                AlarmSound.playSound("alarm.wav");

                // Show a blocking popup (OK or X both close)
                JOptionPane.showOptionDialog(
                        parent,
                        "⏰ Alarm for " + alarm + "!",
                        "Alarm",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        new Object[] { "OK" },
                        "OK"
                );

                // Stop sound after popup closes
                sound.AlarmSound.stopSound();

                lastTriggeredTime = currentTime;
                break;
            }
        }
    }
}