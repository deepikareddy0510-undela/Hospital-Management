
class GreedyScheduler {

    void schedulePatients(PatientLinkedList patients) {

        if (patients.head == null) {
            System.out.println("No patients available for scheduling.");
            return;
        }

        // Count patients
        int count = 0;
        Patient current = patients.head;

        while (current != null) {
            count++;
            current = current.next;
        }

        // Store patients in an array
        Patient[] patientArray = new Patient[count];
        current = patients.head;

        for (int i = 0; i < count; i++) {
            patientArray[i] = current;
            current = current.next;
        }

        boolean[] processed = new boolean[count];

        System.out.println("\n===== GREEDY PATIENT SCHEDULING =====");

        // Select the highest-priority patient first
        for (int i = 0; i < count; i++) {

            int highestIndex = -1;
            int highestPriority = -1;

            for (int j = 0; j < count; j++) {

                if (!processed[j] &&
                    patientArray[j].priority > highestPriority) {

                    highestPriority = patientArray[j].priority;
                    highestIndex = j;
                }
            }

            if (highestIndex == -1) {
                break;
            }

            processed[highestIndex] = true;

            Patient selected = patientArray[highestIndex];

            System.out.println(
                "Patient: " + selected.name +
                " | ID: " + selected.id +
                " | Priority: " + selected.priority
            );
        }

        System.out.println("====================================");
    }
}
