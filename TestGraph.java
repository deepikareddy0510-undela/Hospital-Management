
public class TestGraph {

    public static void main(String[] args) {

        HospitalGraph hospital = new HospitalGraph();

        hospital.addConnection("Reception", "Patient Ward");
        hospital.addConnection("Patient Ward", "Laboratory");
        hospital.addConnection("Laboratory", "Pharmacy");

        hospital.displayGraph();

        hospital.BFS("Reception");

        hospital.DFS("Reception");
    }
}
