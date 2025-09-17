public class StaticVariablesDemo {
    static int count = 0;

    StaticVariablesDemo()
    {
        count++;
    }
public static void main(String[] args) {
        StaticVariablesDemo obj1 = new StaticVariablesDemo();
        StaticVariablesDemo obj2 = new StaticVariablesDemo();
        StaticVariablesDemo obj3 = new StaticVariablesDemo();
        System.out.println("The value of static variable 'staticVar' is: " + StaticVariablesDemo.count);
 }}