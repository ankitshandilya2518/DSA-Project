import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class LifeLineER_Backend {

    private PriorityQueue<Patient> criticalQueue =
            new PriorityQueue<>((a, b) -> b.severity - a.severity);

    private Queue<Patient> normalQueue = new LinkedList<>();
    private HashMap<Integer, Patient> records = new HashMap<>();

    private final String FILE_NAME ="C:/Users/ankit/Desktop/pro/patients.txt";
    public LifeLineER_Backend() {
        loadFromFile();
    }

    public String addPatient(int id, String name, int severity) {

        if (records.containsKey(id))
            return "Patient ID already exists!";

        Patient p = new Patient(id, name, severity, LocalDate.now());
        records.put(id, p);

        if (severity >= 5)
            criticalQueue.add(p);
        else
            normalQueue.add(p);

        saveToFile();
        return "Patient Added:\n" + p;
    }

    public String treatPatient() {
        Patient treated = null;

        if (!criticalQueue.isEmpty())
            treated = criticalQueue.poll();
        else if (!normalQueue.isEmpty())
            treated = normalQueue.poll();

        if (treated == null)
            return "No patients waiting.";

        records.remove(treated.id);
        saveToFile();
        return "Treating:\n" + treated;
    }

    public String displayPatients() {

        StringBuilder sb = new StringBuilder();

        sb.append("--- Critical Patients ---\n");
        PriorityQueue<Patient> temp =
                new PriorityQueue<>((a, b) -> b.severity - a.severity);
        temp.addAll(criticalQueue);

        while (!temp.isEmpty())
            sb.append(temp.poll()).append("\n");

        sb.append("\n--- Normal Patients ---\n");
        for (Patient p : normalQueue)
            sb.append(p).append("\n");

        return sb.toString();
    }

    public String searchPatient(int id) {
        if (records.containsKey(id))
            return "Found:\n" + records.get(id);
        else
            return "Patient not found.";
    }

    private void saveToFile() {
        System.out.println("Saving to: " + new File(FILE_NAME).getAbsolutePath());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Patient p : records.values()) {
                writer.write(p.id + "," + p.name + "," + p.severity + "," + p.arrivalDate);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int severity = Integer.parseInt(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);

                Patient p = new Patient(id, name, severity, date);
                records.put(id, p);

                if (severity >= 5)
                    criticalQueue.add(p);
                else
                    normalQueue.add(p);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}