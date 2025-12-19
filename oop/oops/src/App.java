interface Student {
    int roll = 0;
    String name = "";

    void displayDetails();

    void addDetails(int roll, String name);

}

public class App implements Student {
    public int roll;
    public String name;

    @Override
    public void displayDetails() {
        System.out.println("Roll: " + roll + ", Name: " + name);
    }

    @Override
    public void addDetails(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    public static void main(String[] args) {
        App student = new App();
        student.addDetails(1, "John Doe");
        student.displayDetails();
    }
}