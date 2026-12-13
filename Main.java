import java.util.Scanner;

// =====================================================
// PATIENT NODE
// =====================================================

class Patient {

    int id;
String name;
int age;
String disease;
int priority;
Patient next;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.priority = 0;
        this.next = null;
    }
    
}


// =====================================================
// PATIENT LINKED LIST
// =====================================================

class PatientLinkedList {

    Patient head;

    // INSERT
    void insert(Patient newPatient) {

        if (head == null) {
            head = newPatient;
            return;
        }

        Patient current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newPatient;
    }

    // TRAVERSE / DISPLAY
    void display() {

        if (head == null) {
            System.out.println("\nNo patients found.");
            return;
        }

        Patient current = head;

        System.out.println("\n========== PATIENT LIST ==========");

        while (current != null) {

            System.out.println(
    "ID: " + current.id +
    " | Name: " + current.name +
    " | Age: " + current.age +
    " | Disease: " + current.disease +
    " | Priority: " + current.priority
);

            current = current.next;
        }

        System.out.println("==================================");
    }

    // SEARCH
    Patient search(int id) {

        Patient current = head;

        while (current != null) {

            if (current.id == id) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // DELETE
    boolean delete(int id) {

        if (head == null) {
            return false;
        }

        if (head.id == id) {
            head = head.next;
            return true;
        }

        Patient current = head;

        while (current.next != null) {

            if (current.next.id == id) {

                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // SORT BY PATIENT ID
    void sort() {

        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;

        do {

            swapped = false;

            Patient current = head;

            while (current.next != null) {

                if (current.id > current.next.id) {

                    int tempId = current.id;
                    String tempName = current.name;
                    int tempAge = current.age;
                    String tempDisease = current.disease;
                    int tempPriority = current.priority;

                    current.id = current.next.id;
                    current.name = current.next.name;
                    current.age = current.next.age;
                    current.disease = current.next.disease;

                    current.next.id = tempId;
                    current.next.name = tempName;
                    current.next.age = tempAge;
                    current.next.disease = tempDisease;
                    current.priority = current.next.priority;
current.next.priority = tempPriority;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);

        System.out.println("\nPatients sorted successfully.");
    }
}


// =====================================================
// QUEUE NODE
// =====================================================

class QueueNode {

    Patient patient;
    QueueNode next;

    QueueNode(Patient patient) {
        this.patient = patient;
        this.next = null;
    }
}


// =====================================================
// WAITING QUEUE USING LINKED LIST
// =====================================================

class WaitingQueue {

    QueueNode front;
    QueueNode rear;

    // ENQUEUE
    void enqueue(Patient patient) {

        QueueNode newNode = new QueueNode(patient);

        if (rear == null) {

            front = newNode;
            rear = newNode;

        } else {

            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(
            patient.name + " added to waiting queue."
        );
    }

    // DEQUEUE
    Patient dequeue() {

        if (front == null) {
            return null;
        }

        Patient patient = front.patient;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        return patient;
    }

    // DISPLAY QUEUE
    void display() {

        if (front == null) {

            System.out.println("\nWaiting queue is empty.");
            return;
        }

        QueueNode current = front;

        System.out.println("\n========== WAITING QUEUE ==========");

        while (current != null) {

            System.out.println(
    "ID: " + current.patient.id +
    " | Name: " + current.patient.name +
    " | Priority: " + current.patient.priority
);
            

            current = current.next;
        }

        System.out.println("====================================");
    }
}


// =====================================================
// STACK NODE
// =====================================================

class StackNode {

    Patient patient;
    StackNode next;

    StackNode(Patient patient) {
        this.patient = patient;
        this.next = null;
    }
}


// =====================================================
// EMERGENCY STACK
// =====================================================

class EmergencyStack {

    StackNode top;

    // PUSH
    void push(Patient patient) {

        StackNode newNode = new StackNode(patient);

        newNode.next = top;
        top = newNode;

        System.out.println(
            patient.name + " added as emergency patient."
        );
    }

    // POP
    Patient pop() {

        if (top == null) {
            return null;
        }

        Patient patient = top.patient;

        top = top.next;

        return patient;
    }

    // DISPLAY
    void display() {

        if (top == null) {

            System.out.println("\nNo emergency patients.");
            return;
        }

        StackNode current = top;

        System.out.println("\n======= EMERGENCY PATIENTS =======");

        while (current != null) {

            System.out.println(
                "ID: " + current.patient.id +
                " | Name: " + current.patient.name
            );

            current = current.next;
        }

        System.out.println("==================================");
    }
}


// =====================================================
// DISCHARGE HISTORY STACK
// =====================================================

class DischargeStack {

    StackNode top;

    // PUSH
    void push(Patient patient) {

        StackNode newNode = new StackNode(patient);

        newNode.next = top;
        top = newNode;
    }

    // DISPLAY
    void display() {

        if (top == null) {

            System.out.println("\nNo discharge history.");
            return;
        }

        StackNode current = top;

        System.out.println("\n======= DISCHARGE HISTORY =======");

        while (current != null) {

            System.out.println(
                "ID: " + current.patient.id +
                " | Name: " + current.patient.name +
                " | Disease: " + current.patient.disease
            );

            current = current.next;
        }

        System.out.println("=================================");
    }
}


// =====================================================
// EXPRESSION STACK
// =====================================================

class ExpressionStack {

    int[] stack = new int[100];
    int top = -1;

    void push(int value) {
        stack[++top] = value;
    }

    int pop() {
        return stack[top--];
    }

    // BASIC POSTFIX EXPRESSION EVALUATION
    int evaluate(String expression) {

        String[] tokens = expression.split(" ");

        for (String token : tokens) {

            if (token.matches("\\d+")) {

                push(Integer.parseInt(token));

            } else {

                int b = pop();
                int a = pop();

                switch (token) {

                    case "+":
                        push(a + b);
                        break;

                    case "-":
                        push(a - b);
                        break;

                    case "*":
                        push(a * b);
                        break;

                    case "/":
                        push(a / b);
                        break;

                    default:
                        System.out.println(
                            "Invalid operator: " + token
                        );
                }
            }
        }

        return pop();
    }
}


// =====================================================
// MAIN PROGRAM
// =====================================================

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientLinkedList patients = new PatientLinkedList();


// Load previously saved patient records
PatientFileStorage.loadPatients(patients);


        WaitingQueue waitingQueue = new WaitingQueue();

        GreedyScheduler greedyScheduler  = new GreedyScheduler();

        EmergencyStack emergencyStack = new EmergencyStack();

        DischargeStack dischargeStack = new DischargeStack();

        // Load previously saved discharge history
PatientFileStorage.loadDischargeHistory(dischargeStack);

        ExpressionStack expressionStack = new ExpressionStack();
        
BinarySearchTree patientTree = new BinarySearchTree();

// Rebuild BST using saved patient records
Patient currentPatient = patients.head;

while (currentPatient != null) {
    patientTree.insert(currentPatient.id, currentPatient.name);
    currentPatient = currentPatient.next;
}

HospitalGraph hospitalGraph = new HospitalGraph();

// Connect hospital departments
hospitalGraph.addConnection("Reception", "Patient Ward");
hospitalGraph.addConnection("Patient Ward", "Laboratory");
hospitalGraph.addConnection("Laboratory", "Pharmacy");


        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("     HOSPITAL PATIENT MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Add to Waiting Queue");
            System.out.println("6. Call Next Patient");
            System.out.println("7. Add Emergency Patient");
            System.out.println("8. Treat Emergency Patient");
            System.out.println("9. Discharge Patient");
            System.out.println("10. View Discharge History");
            System.out.println("11. Sort Patients");
            System.out.println("12. Expression Handling");
            System.out.println("13. BST Inorder Traversal");
System.out.println("14. BST Preorder Traversal");
System.out.println("15. BST Postorder Traversal");
System.out.println("16. Search Patient in BST");
System.out.println("17. Display Hospital Graph");
System.out.println("18. BFS Traversal");
System.out.println("19. DFS Traversal");
System.out.println("20. Binary Search Patient");
System.out.println("21. Greedy Patient Priority Scheduling");

System.out.println("22. Exit");
        
            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // -----------------------------------------
                // ADD PATIENT
                // -----------------------------------------

                case 1:

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    System.out.println("Priority: 1 = Low, 2 = Medium, 3 = High, 4 = Emergency");
System.out.print("Enter Patient Priority (1-4): ");
int priority = sc.nextInt();
sc.nextLine();

while (priority < 1 || priority > 4) {
    System.out.print("Invalid priority. Enter 1-4: ");
    priority = sc.nextInt();
    sc.nextLine();
}

                    Patient newPatient =
                        new Patient(id, name, age, disease);
                        newPatient.priority = priority;

                    patients.insert(newPatient);
                    patientTree.insert(id, name);


// Save patient records to file
PatientFileStorage.savePatients(patients);


                    System.out.println(
                        "\nPatient added successfully!"
                    );

                    break;


                // -----------------------------------------
                // VIEW PATIENTS
                // -----------------------------------------

                case 2:

                    patients.display();

                    break;


                // -----------------------------------------
                // SEARCH PATIENT
                // -----------------------------------------

                case 3:

                    System.out.print(
                        "Enter Patient ID to search: "
                    );

                    int searchId = sc.nextInt();

                    Patient found = patients.search(searchId);

                    if (found != null) {

                        System.out.println("\nPatient Found:");
                        System.out.println("ID: " + found.id);
                        System.out.println("Name: " + found.name);
                        System.out.println("Age: " + found.age);
                        System.out.println(
                            "Disease: " + found.disease
                        );

                    } else {

                        System.out.println(
                            "\nPatient not found."
                        );
                    }

                    break;


                // -----------------------------------------
                // DELETE PATIENT
                // -----------------------------------------

                case 4:

                    System.out.print(
                        "Enter Patient ID to delete: "
                    );

                    int deleteId = sc.nextInt();

                    
if (patients.delete(deleteId)) {

    // Update the saved patient records
    PatientFileStorage.savePatients(patients);

    System.out.println(
        "\nPatient deleted successfully."
    );

} else {

    System.out.println(
        "\nPatient not found."
    );
}


                    break;


                // -----------------------------------------
                // WAITING QUEUE
                // -----------------------------------------

                case 5:

                    System.out.print(
                        "Enter Patient ID for queue: "
                    );

                    int queueId = sc.nextInt();

                    Patient queuePatient =
                        patients.search(queueId);

                    if (queuePatient != null) {

                        waitingQueue.enqueue(queuePatient);

                    } else {

                        System.out.println(
                            "\nPatient not found."
                        );
                    }

                    break;


                // -----------------------------------------
                // CALL NEXT PATIENT
                // -----------------------------------------

                case 6:

                    Patient nextPatient =
                        waitingQueue.dequeue();

                    if (nextPatient != null) {

                        System.out.println(
                            "\nCalling Patient: " +
                            nextPatient.name
                        );

                    } else {

                        System.out.println(
                            "\nWaiting queue is empty."
                        );
                    }

                    break;


                // -----------------------------------------
                // EMERGENCY PATIENT
                // -----------------------------------------

                case 7:

                    System.out.print(
                        "Enter Emergency Patient ID: "
                    );

                    int emergencyId = sc.nextInt();

                    Patient emergencyPatient =
                        patients.search(emergencyId);

                    if (emergencyPatient != null) {

                        emergencyStack.push(emergencyPatient);

                    } else {

                        System.out.println(
                            "\nPatient not found."
                        );
                    }

                    break;


                // -----------------------------------------
                // TREAT EMERGENCY PATIENT
                // -----------------------------------------

                case 8:

                    Patient emergency =
                        emergencyStack.pop();

                    if (emergency != null) {

                        System.out.println(
                            "\nTreating Emergency Patient: " +
                            emergency.name
                        );

                    } else {

                        System.out.println(
                            "\nNo emergency patients."
                        );
                    }

                    break;


                // -----------------------------------------
                // DISCHARGE PATIENT
                // -----------------------------------------

                case 9:

                    System.out.print(
                        "Enter Patient ID to discharge: "
                    );

                    int dischargeId = sc.nextInt();

                    Patient dischargePatient =
                        patients.search(dischargeId);

                    
if (dischargePatient != null) {

    dischargeStack.push(dischargePatient);

    patients.delete(dischargeId);

    // Save active patient records
    PatientFileStorage.savePatients(patients);

    // Save discharge history permanently
    PatientFileStorage.saveDischargeHistory(dischargeStack);

    System.out.println(
        "\nPatient discharged successfully."
    );

} 

                     else {

                        System.out.println(
                            "\nPatient not found."
                        );
                    }

                    break;


                // -----------------------------------------
                // DISCHARGE HISTORY
                // -----------------------------------------

                case 10:

                    dischargeStack.display();

                    break;


                // -----------------------------------------
                // SORT PATIENTS
                // -----------------------------------------

                case 11:

                    patients.sort();

                    patients.display();

                    break;


                // -----------------------------------------
                // EXPRESSION HANDLING
                // -----------------------------------------

                case 12:

                    System.out.println(
                        "\nEnter a POSTFIX expression."
                    );

                    System.out.println(
                        "Example: 5 3 + 2 *"
                    );

                    System.out.print(
                        "Expression: "
                    );

                    String expression = sc.nextLine();

                    try {

                        int result =
                            expressionStack.evaluate(expression);

                        System.out.println(
                            "Result: " + result
                        );

                    } catch (Exception e) {

                        System.out.println(
                            "Invalid expression."
                        );
                    }

                    break;


                
                
case 13:
    System.out.println("\n=== BST INORDER ===");
    patientTree.inorder();
    break;

case 14:
    System.out.println("\n=== BST PREORDER ===");
    patientTree.preorder();
    break;

case 15:
    System.out.println("\n=== BST POSTORDER ===");
    patientTree.postorder();
    break;

case 16:
    System.out.print("Enter Patient ID to search in BST: ");
    int treeId = sc.nextInt();

    TreeNode treePatient = patientTree.search(treeId);

    if (treePatient != null) {
        System.out.println("Patient found: "
                + treePatient.patientName);
    } else {
        System.out.println("Patient not found in BST.");
    }
    break;

case 17:
    hospitalGraph.displayGraph();
    break;

case 18:
    hospitalGraph.BFS("Reception");
    break;

case 19:
    hospitalGraph.DFS("Reception");
    break;


    case 20:
    System.out.print("Enter Patient ID to search: ");
    int binarySearchId = sc.nextInt();

    patients.sort();

    int count = 0;
    Patient current = patients.head;

    while (current != null) {
        count++;
        current = current.next;
    }

    Patient[] patientArray = new Patient[count];
    current = patients.head;

    for (int i = 0; i < count; i++) {
        patientArray[i] = current;
        current = current.next;
    }

    int low = 0;
    int high = count - 1;
    Patient binaryFound = null;

    while (low <= high) {
        int mid = low + (high - low) / 2;

        if (patientArray[mid].id == binarySearchId) {
            binaryFound = patientArray[mid];
            break;
        } else if (patientArray[mid].id < binarySearchId) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }

    if (binaryFound != null) {
        System.out.println("Patient found!");
        System.out.println("ID: " + binaryFound.id);
        System.out.println("Name: " + binaryFound.name);
        System.out.println("Age: " + binaryFound.age);
        System.out.println("Disease: " + binaryFound.disease);
        System.out.println("Priority: " + binaryFound.priority);
    } else {
        System.out.println("Patient not found.");
    }
    break;
    case 21:

    greedyScheduler.schedulePatients(patients);

    break;

case 22:
    System.out.println("Thank you for using Hospital Patient Management System!");
    System.out.println("Exiting Hospital Management System..");
    break;

default:
    System.out.println("\nInvalid choice. Please try again.");
    break;
}
// -----------------------------------------
                // EXIT
                // -----------------------------------------


} while (choice != 22);

sc.close();
}
}
