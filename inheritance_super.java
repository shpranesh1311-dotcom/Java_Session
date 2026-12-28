class fruit{
    String name = "Jackfruit";
    
    
}
class juice extends fruit{
    String name = "Muskmelon juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class inheritance_super{
    public static void main(String[] args){
        juice s = new juice();
        s.display();
        
    }
}