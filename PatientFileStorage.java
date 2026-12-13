
import java.io.*;
import java.nio.file.*;

class PatientFileStorage {

    private static final String FILE_NAME = "patients.txt";

    // Save all patient records
    static void savePatients(PatientLinkedList patients) {

        try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(FILE_NAME))) {

            Patient current = patients.head;

            while (current != null) {

                writer.write(
                    current.id + "\t" +
                    current.name + "\t" +
                    current.age + "\t" +
                    current.disease + "\t" +
                    current.priority
                );

                writer.newLine();
                current = current.next;
            }

            System.out.println("Patient records saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving patient records: "
                    + e.getMessage());
        }
    }

    // Load previously saved patient records
    static void loadPatients(PatientLinkedList patients) {

        Path file = Paths.get(FILE_NAME);

        if (!Files.exists(file)) {
            return;
        }

        try (BufferedReader reader =
                 Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\t", -1);

                if (data.length != 5) {
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String disease = data[3];
                int priority = Integer.parseInt(data[4]);

                // Avoid loading a duplicate patient ID
                if (patients.search(id) == null) {

                    Patient patient =
                        new Patient(id, name, age, disease);

                    patient.priority = priority;
                    patients.insert(patient);
                }
            }

            System.out.println("Patient records loaded successfully.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading patient records: "
                    + e.getMessage());
        }
    }

    
    // Save discharge history permanently
    static void saveDischargeHistory(DischargeStack history) {

        try (BufferedWriter writer =
                 Files.newBufferedWriter(
                     Paths.get("discharge_history.txt"))) {

            StackNode current = history.top;

            while (current != null) {
                Patient p = current.patient;

                writer.write(
                    p.id + "\t" +
                    p.name + "\t" +
                    p.age + "\t" +
                    p.disease + "\t" +
                    p.priority
                );

                writer.newLine();
                current = current.next;
            }

            System.out.println("Discharge history saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving discharge history: "
                    + e.getMessage());
        }
    }

    // Load saved discharge history
    static void loadDischargeHistory(DischargeStack history) {

        Path file = Paths.get("discharge_history.txt");

        if (!Files.exists(file)) {
            return;
        }

        try (BufferedReader reader =
                 Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\t", -1);

                if (data.length != 5) {
                    continue;
                }

                Patient p = new Patient(
                    Integer.parseInt(data[0]),
                    data[1],
                    Integer.parseInt(data[2]),
                    data[3]
                );

                p.priority = Integer.parseInt(data[4]);
                history.push(p);
            }

            System.out.println("Discharge history loaded successfully.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading discharge history: "
                    + e.getMessage());
        }
    }


}
