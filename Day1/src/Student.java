public class Student {
    String name;
    int age;
    String phone;
    String sex;
    boolean attandance;

    Student(String name, int age, String phone, String sex) {
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.sex = sex;
    }

    public void getter() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Phone: " + this.phone);
        System.out.println("Sex: " + this.sex);
        System.out.println("Attandance: " + this.attandance);

    }

    public void attandance(boolean attandance) {
        this.attandance = attandance;
    }

}
