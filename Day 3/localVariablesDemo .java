public class localVariablesDemo 
{
    public void showmessage(){ 
    
      String message = "Hello from local variable!";
        System.out.println(message);
    
    }

   public static void main(String[] args) {
       localVariablesDemo  obj= new localVariablesDemo();
       obj.showmessage();
   }
}
