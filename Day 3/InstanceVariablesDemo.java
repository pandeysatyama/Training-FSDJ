public class InstanceVariablesDemo {
    int value = 42;

    public static void main(String[] args) {
        InstanceVariablesDemo obj1 = new InstanceVariablesDemo();
        InstanceVariablesDemo obj2 = new InstanceVariablesDemo();
        obj2.value = 100;
        System.out.println("The value of instance variable 'value' is: " + obj1.value);
        System.out.println("The value of instance variable 'value' is: " + obj2.value);
    }
}