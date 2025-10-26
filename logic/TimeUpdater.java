package logic;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class TimeUpdater extends Thread {
    private JLabel timeLabel;
    private AlarmManager alarmManager;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

    public TimeUpdater(JLabel timeLabel, AlarmManager alarmManager) {
        this.timeLabel = timeLabel;
        this.alarmManager = alarmManager;
    }

    @Override
    public void run() {
        while (true) {
            Calendar now = Calendar.getInstance();
            String currentTime = timeFormat.format(now.getTime());
            SwingUtilities.invokeLater(() -> timeLabel.setText(currentTime));
            String shortTime = currentTime.substring(0, 5);
            alarmManager.checkAlarms(shortTime);
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }
}