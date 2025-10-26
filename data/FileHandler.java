package data;

import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE_NAME = "alarms.txt";

    public List<String> loadAlarms() {
        List<String> alarms = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return alarms;
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) alarms.add(line.trim());
        } catch (IOException e) {
            System.out.println("Error loading alarms: " + e.getMessage());
        }
        return alarms;
    }

    public void saveAlarms(List<String> alarms) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String alarm : alarms) {
                w.write(alarm);
                w.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving alarms: " + e.getMessage());
        }
    }
}