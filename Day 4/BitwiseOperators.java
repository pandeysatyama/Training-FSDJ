public class BitwiseOperators {

    public static void main(String[] args) {
        int a = 5;  
        int b = 3; 
        int andResult = a & b;  
        System.out.println("Bitwise AND ("+ a + " & " + b + "): "   + andResult);
        "(binary: " + Integer.toBinaryString(andResult) + ")";

        int orResult = a | b;
        System.out.println("Bitwise OR ("+ a + " | " + b + "): " +( orResult));
        "(binary: " + Integer.toBinaryString(orResult) + ")";
    }}