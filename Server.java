

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Server {

    // Shared in-memory data structures used by the website endpoints.
    static PatientLinkedList patients = new PatientLinkedList();
    static WaitingQueue waitingQueue = new WaitingQueue();
    static EmergencyStack emergencyStack = new EmergencyStack();
    static DischargeStack dischargeStack = new DischargeStack();
    static BinarySearchTree patientTree = new BinarySearchTree();
    static HospitalGraph hospitalGraph = new HospitalGraph();

    static {
        hospitalGraph.addConnection("Reception", "Patient Ward");
        hospitalGraph.addConnection("Patient Ward", "Laboratory");
        hospitalGraph.addConnection("Laboratory", "Pharmacy");
    }

    public static void main(String[] args) throws IOException {
        // Load previously saved records before starting the website.



try {
    PatientFileStorage.loadPatients(patients);
    PatientFileStorage.loadDischargeHistory(dischargeStack);
    rebuildPatientTree();

    System.out.println("Website records loaded successfully.");
} catch (Exception e) {
    System.out.println("Error loading records: " + e.getMessage());
}
HttpServer server = HttpServer.create(
    new InetSocketAddress(8080), 0
);

        // REGISTER USER
        server.createContext("/register", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "POST")) return;

            try {
                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                Map<String, String> data = parseForm(body);

                String name = required(data, "name");
                String email = required(data, "email");
                String phone = data.getOrDefault("phone", "");
                String password = required(data, "password");

                String result = RegistrationService.register(
                    name, email, phone, password
                );

                sendResponse(exchange, 201, result);

            } catch (IllegalArgumentException e) {
                sendResponse(exchange, 400, e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, 500,
                    "Registration failed. Please try again.");
            }
        });

        // Serve the existing website files from the front-end folder.
        // Examples: /, /index.html, /style.css, and /script.js
        server.createContext("/", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "GET")) return;

            String requestPath = exchange.getRequestURI().getPath();
            String fileName;
            if (requestPath.equals("/") || requestPath.equals("/index.html")) {
                fileName = "index.html";
            } else if (requestPath.equals("/style.css")) {
                fileName = "style.css";
            } else if (requestPath.equals("/script.js")) {
                fileName = "script.js";
            } else {
                sendResponse(exchange, 404, "Page not found.");
                return;
            }

            Path filePath = Path.of("front-end", fileName);
            try {
                byte[] content = Files.readAllBytes(filePath);
                String contentType;
                if (fileName.endsWith(".html")) {
                    contentType = "text/html; charset=UTF-8";
                } else if (fileName.endsWith(".css")) {
                    contentType = "text/css; charset=UTF-8";
                } else {
                    contentType = "text/javascript; charset=UTF-8";
                }
                exchange.getResponseHeaders().set("Content-Type", contentType);
                exchange.getResponseHeaders().set("Cache-Control", "no-cache");
                exchange.sendResponseHeaders(200, content.length);
                try (OutputStream output = exchange.getResponseBody()) {
                    output.write(content);
                }
            } catch (IOException e) {
                sendResponse(exchange, 500,
                    "Unable to load " + fileName + ". Make sure the front-end folder and file exist.");
            }
        });

        // 1. ADD PATIENT
        server.createContext("/addPatient", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "POST")) return;
            try {
                Map<String, String> data = parseForm(
                    new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                int id = Integer.parseInt(required(data, "id"));
                String name = required(data, "name").trim();
                int age = Integer.parseInt(required(data, "age"));
                String disease = required(data, "disease").trim();

                if (id < 0 || name.isEmpty() || disease.isEmpty() || age < 0) {
                    sendResponse(exchange, 400, "Please enter valid patient details.");
                    return;
                }
                if (patients.search(id) != null) {
                    sendResponse(exchange, 409, "A patient with this ID already exists.");
                    return;
                }
                Patient patient = new Patient(id, name, age, disease);
                patients.insert(patient);
                patientTree.insert(id, name);
                saveHospitalData();
                sendResponse(exchange, 200, "Patient added successfully!");
            } catch (Exception e) {
                sendResponse(exchange, 400, "Error adding patient. Check the submitted details.");
            }
        });

        // 2. VIEW PATIENTS: id|name|age|disease per line
        server.createContext("/patients", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "GET")) return;
            StringBuilder response = new StringBuilder();
            Patient current = patients.head;
            while (current != null) {
                response.append(current.id).append('|')
                    .append(clean(current.name)).append('|')
                    .append(current.age).append('|')
                    .append(clean(current.disease)).append('\n');
                current = current.next;
            }
            sendResponse(exchange, 200, response.toString());
        });

        // 3. SEARCH PATIENT IN LINKED LIST
        server.createContext("/searchPatient", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "GET")) return;
            try {
                int id = getIdFromQuery(exchange);
                Patient patient = patients.search(id);
                if (patient == null) {
                    sendResponse(exchange, 404, "Patient not found.");
                } else {
                    sendResponse(exchange, 200, patient.id + "|" + clean(patient.name) + "|"
                        + patient.age + "|" + clean(patient.disease));
                }
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 4. DELETE PATIENT
        server.createContext("/deletePatient", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            if (!requireMethod(exchange, "GET")) return;
            try {
                int id = getIdFromQuery(exchange);
                if (patients.delete(id)) {
                    rebuildPatientTree();
                    saveHospitalData();
                    sendResponse(exchange, 200, "Patient deleted successfully.");
                } else {
                    sendResponse(exchange, 404, "Patient not found.");
                }
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 5. ADD PATIENT TO WAITING QUEUE
        server.createContext("/enqueue", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            try {
                int id = getIdFromQuery(exchange);
                Patient patient = patients.search(id);
                if (patient == null) sendResponse(exchange, 404, "Patient not found.");
                else {
                    waitingQueue.enqueue(patient);
                    sendResponse(exchange, 200, patient.name + " added to waiting queue.");
                }
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 6. CALL NEXT PATIENT FROM WAITING QUEUE
        server.createContext("/dequeue", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            Patient patient = waitingQueue.dequeue();
            if (patient == null) sendResponse(exchange, 404, "Waiting queue is empty.");
            else sendResponse(exchange, 200, "Calling Patient: " + patient.name);
        });

        // 7. ADD EMERGENCY PATIENT
        server.createContext("/emergencyPush", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            try {
                int id = getIdFromQuery(exchange);
                Patient patient = patients.search(id);
                if (patient == null) sendResponse(exchange, 404, "Patient not found.");
                else {
                    emergencyStack.push(patient);
                    sendResponse(exchange, 200, patient.name + " added as emergency patient.");
                }
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 8. TREAT EMERGENCY PATIENT
        server.createContext("/emergencyPop", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            Patient patient = emergencyStack.pop();
            if (patient == null) sendResponse(exchange, 404, "No emergency patients.");
            else sendResponse(exchange, 200, "Treating Emergency Patient: " + patient.name);
        });

        // 9. DISCHARGE PATIENT
        server.createContext("/discharge", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            try {
                int id = getIdFromQuery(exchange);
                Patient patient = patients.search(id);
                if (patient == null) sendResponse(exchange, 404, "Patient not found.");
                else {
                    dischargeStack.push(patient);
                    patients.delete(id);
                    rebuildPatientTree();
                    saveHospitalData();
                    sendResponse(exchange, 200, "Patient discharged successfully.");
                }
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 10. DISCHARGE HISTORY
        server.createContext("/dischargeHistory", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            StringBuilder response = new StringBuilder();
            StackNode current = dischargeStack.top;
            while (current != null) {
                Patient patient = current.patient;
                response.append(patient.id).append('|').append(clean(patient.name)).append('|')
                    .append(patient.age).append('|').append(clean(patient.disease)).append('\n');
                current = current.next;
            }
            sendResponse(exchange, 200, response.toString());
        });

        // 11. SORT PATIENTS
        server.createContext("/sortPatients", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            patients.sort();
            rebuildPatientTree();
            saveHospitalData();
            sendResponse(exchange, 200, "Patients sorted successfully.");
        });

        // 12. POSTFIX EXPRESSION EVALUATION
        server.createContext("/expression", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            try {
                String query = exchange.getRequestURI().getRawQuery();
                if (query == null || !query.startsWith("value=")) {
                    sendResponse(exchange, 400, "Expression is required.");
                    return;
                }
                String expression = URLDecoder.decode(query.substring(6), StandardCharsets.UTF_8);
                ExpressionStack stack = new ExpressionStack();
                int result = stack.evaluate(expression);
                sendResponse(exchange, 200, "Result: " + result);
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid expression.");
            }
        });

        // 13. BST INORDER
        server.createContext("/bst/inorder", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            StringBuilder out = new StringBuilder();
            inorder(patientTree.root, out);
            sendResponse(exchange, 200, out.toString());
        });

        // 14. BST PREORDER
        server.createContext("/bst/preorder", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            StringBuilder out = new StringBuilder();
            preorder(patientTree.root, out);
            sendResponse(exchange, 200, out.toString());
        });

        // 15. BST POSTORDER
        server.createContext("/bst/postorder", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            StringBuilder out = new StringBuilder();
            postorder(patientTree.root, out);
            sendResponse(exchange, 200, out.toString());
        });

        // 16. SEARCH PATIENT IN BST
        server.createContext("/bst/search", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            try {
                int id = getIdFromQuery(exchange);
                TreeNode patient = patientTree.search(id);
                if (patient == null) sendResponse(exchange, 404, "Patient not found in BST.");
                else sendResponse(exchange, 200,
                    patient.patientId + "|" + clean(patient.patientName));
            } catch (Exception e) {
                sendResponse(exchange, 400, "Invalid Patient ID.");
            }
        });

        // 17. DISPLAY HOSPITAL DEPARTMENT GRAPH
        server.createContext("/graph", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            sendResponse(exchange, 200, graphText());
        });

        // 18. BREADTH-FIRST SEARCH
        server.createContext("/graph/bfs", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            sendResponse(exchange, 200, graphTraversal("Reception", false));
        });

        // 19. DEPTH-FIRST SEARCH
        server.createContext("/graph/dfs", exchange -> {
            addCors(exchange);
            if (handleOptions(exchange)) return;
            sendResponse(exchange, 200, graphTraversal("Reception", true));
        });

        server.setExecutor(null);
        server.start();

        System.out.println("========================================");
        System.out.println(" Medicare Hospital Java Server");
        System.out.println(" Server started successfully!");
        System.out.println(" http://localhost:8080");
        System.out.println("========================================");
    }

    static void rebuildPatientTree() {
        patientTree = new BinarySearchTree();
        Patient current = patients.head;
        while (current != null) {
            patientTree.insert(current.id, current.name);
            current = current.next;
        }
    }

    static void inorder(TreeNode node, StringBuilder out) {
        if (node != null) {
            inorder(node.left, out);
            out.append(node.patientId).append('|').append(clean(node.patientName)).append('\n');
            inorder(node.right, out);
        }
    }

    static void preorder(TreeNode node, StringBuilder out) {
        if (node != null) {
            out.append(node.patientId).append('|').append(clean(node.patientName)).append('\n');
            preorder(node.left, out);
            preorder(node.right, out);
        }
    }

    static void postorder(TreeNode node, StringBuilder out) {
        if (node != null) {
            postorder(node.left, out);
            postorder(node.right, out);
            out.append(node.patientId).append('|').append(clean(node.patientName)).append('\n');
        }
    }

    static String graphText() {
        return "Reception -> [Patient Ward]\n"
            + "Patient Ward -> [Reception, Laboratory]\n"
            + "Laboratory -> [Patient Ward, Pharmacy]\n"
            + "Pharmacy -> [Laboratory]\n";
    }

    static String graphTraversal(String start, boolean depthFirst) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        connect(graph, "Reception", "Patient Ward");
        connect(graph, "Patient Ward", "Laboratory");
        connect(graph, "Laboratory", "Pharmacy");
        StringBuilder out = new StringBuilder();
        Set<String> visited = new LinkedHashSet<>();
        if (depthFirst) {
            dfs(start, graph, visited, out);
        } else {
            Queue<String> queue = new ArrayDeque<>();
            queue.add(start);
            visited.add(start);
            while (!queue.isEmpty()) {
                String department = queue.remove();
                out.append(department).append('\n');
                for (String next : graph.getOrDefault(department, List.of())) {
                    if (visited.add(next)) queue.add(next);
                }
            }
        }
        return out.toString();
    }

    static void connect(Map<String, List<String>> graph, String a, String b) {
        graph.computeIfAbsent(a, key -> new ArrayList<>());
        graph.computeIfAbsent(b, key -> new ArrayList<>());
        if (!graph.get(a).contains(b)) graph.get(a).add(b);
        if (!graph.get(b).contains(a)) graph.get(b).add(a);
    }

    static void dfs(String department, Map<String, List<String>> graph,
                    Set<String> visited, StringBuilder out) {
        if (!visited.add(department)) return;
        out.append(department).append('\n');
        for (String next : graph.getOrDefault(department, List.of())) {
            dfs(next, graph, visited, out);
        }
    }

    static int getIdFromQuery(HttpExchange exchange) {
        String query = exchange.getRequestURI().getRawQuery();
        if (query == null) throw new IllegalArgumentException("Missing query");
        for (String part : query.split("&")) {
            String[] pair = part.split("=", 2);
            if (pair.length == 2 && pair[0].equals("id")) {
                return Integer.parseInt(URLDecoder.decode(pair[1], StandardCharsets.UTF_8));
            }
        }
        throw new IllegalArgumentException("Patient ID is required");
    }

    static Map<String, String> parseForm(String body) {
        Map<String, String> result = new LinkedHashMap<>();
        if (body == null || body.isEmpty()) return result;
        for (String part : body.split("&")) {
            String[] pair = part.split("=", 2);
            if (pair.length == 2) {
                result.put(URLDecoder.decode(pair[0], StandardCharsets.UTF_8),
                    URLDecoder.decode(pair[1], StandardCharsets.UTF_8));
            }
        }
        return result;
    }

    static String required(Map<String, String> data, String key) {
        String value = data.get(key);
        if (value == null) throw new IllegalArgumentException("Missing " + key);
        return value;
    }

    static String clean(String value) {
        if (value == null) return "";
        return value.replace("|", "/").replace("\r", " ").replace("\n", " ");
    }

    static boolean requireMethod(HttpExchange exchange, String method) throws IOException {
        if (exchange.getRequestMethod().equalsIgnoreCase(method)) return true;
        sendResponse(exchange, 405, "Only " + method + " method is allowed.");
        return false;
    }

    static boolean handleOptions(HttpExchange exchange) throws IOException {
        if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
            addCors(exchange);
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return true;
        }
        return false;
    }

    static void addCors(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
    }

    static void sendResponse(HttpExchange exchange, int status, String response) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }


    }
static void saveHospitalData() {
    try {
        PatientFileStorage.savePatients(patients);
        PatientFileStorage.saveDischargeHistory(dischargeStack);
        System.out.println("Hospital records saved successfully.");
    } catch (Exception e) {
        System.out.println("Error saving hospital records: " + e.getMessage());
    }
}

}

        

