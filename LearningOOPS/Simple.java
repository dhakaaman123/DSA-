
public class  Simple {
    public static void main(String[] args){
        Pen p1 = new Pen();
        p1.setColor("Pink");
        p1.setTip(5);
        System.out.println(p1.color);
        System.out.println(p1.tip);
        BankAccount  B1 = new BankAccount();
        B1.setPassword("Aman_Dhaka");
        System.out.println(B1.getPassword());
    }
    
}
class Pen{
    String color;
    int tip;
     void setColor(String color){
        this.color = color;
    }
    void setTip(int tip){
        this.tip = tip;
    }
}

class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pass){
        password = pass;
    }
    public String getPassword(){
        return password;
    }
}

