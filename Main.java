
public class Main {

    public static void main(String[] args) {

        System.out.println("Increment/Decrement");
        Increment i1 = new Increment();
        i1.incrementDecrement();
        System.out.println("Comparision!!!");
        Comparision c1 = new Comparision();
        c1.comparisons();
        System.out.println("Logical");
        Logical l1 = new Logical();
        l1.logical();
        System.out.println("Assignment operator:");
        AssignmentOp a1 = new AssignmentOp();
        a1.assignmentop();
    }
}
