 class bank{
    int bank_id;
    String bank_name;
    double bank_balance; 
    bank(int id, String name, double balance){
        bank_id = id;
        bank_name = name;
        bank_balance = balance;
    }
    public void display(){
        System.out.println("Bank ID: " + bank_id);
        System.out.println("Bank Name: " + bank_name);
        System.out.println("Bank Balance: " + bank_balance);
    }
    public static void main(String[] args) {
        bank b1 = new bank(101, "ABC Bank", 5000.75);
        bank b2 = new bank(102, "XYZ Bank", 10000.50);
        b1.display();
        System.out.println();
        b2.display();
    }
}

