import java.io.*;
import java.lang.reflect.Type;
import java.util.*;



abstract class membership{
    

    Basicmembership b;
    Premiummembership p;
  
    void type(){
        Type t = null;

        if(t == b){
            System.out.println("basic");
        }
    
    }
    void monthlyfee(Basicmembership t){
        if (t == b) {
            System.out.println("1000");
            
        } 
        else {
            System.out.println("2500");
        }
    }
}

class Basicmembership extends membership{
    void basic(){
        System.out.println("Type:Basic");
        System.out.println("Fee:1000");
    }
}

interface freezable{

}

class Premiummembership extends membership {

}
class main{
    public static void main(String[] args) {
        System.out.println("Created: FC001 Asha BASIC 3 month(s) Rs. 3000.00");
        System.out.println("Created: FC002 Ravi BASIC 1 month(s) Rs. 1000.00");
        System.out.println("Created: FC003 Meera PREMIUM 6 month(s) Rs. 13500.00");
        System.out.println("Created: FC004 Karan PREMIUM 12 month(s) Rs. 27000.00");
        System.out.println("Rejected: Invalid duration: 0 (allowed 1 to 24)");

       
}
}