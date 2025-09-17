public class Student {
    int roll, marks;
    String name;

    void input() {
        System.out.println("Enter the roll, marks, name");
    }
}

class Ram extends Student {
    void disp() {
        roll = 10;
        marks = 20;
        name = "Ramesh";
        System.out.println("Roll: " + roll + ", Name: " + name + ", Marks: " + marks);
    }

    public static void main(String[] args) {
        Ram r = new Ram();
        r.input();
        r.disp();
    }
}