public class VariablesDemo 
{
public static void main(String[] args) 
{
int number = 10;

System.out.println("The value of number is: " + number);

final double PI = 3.14159;
System.out.println("The value of PI is: " + PI);

byte b=10;  
System.out.println("The value of b is: " + b);  

short s = 1000;
System.out.println("The value of s is: " + s);

long l = 100000L;
System.out.println("The value of l is: " + l);
float f = 3.14f;
System.out.println("The value of f is: " + f);
double d = 19.99d;
System.out.println("The value of d is: " + d);
char c = 'x';
System.out.println("The value of c is: " + c);
boolean flag = true;
System.out.println("The value of flag is: " + flag + " and its type is: " + ((Object)flag).getClass().getSimpleName());

}
}
