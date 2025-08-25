
package oopl;


public class Banker {
  
    
    
    void method(String n,int i,String ad,int a){
        System.out.println("Name is:"+n);
        System.out.println("Id is:"+i);
        System.out.println("Adress is:"+ad);
        System.out.println("Age is:"+a);
        System.out.println("\n\n");
        
    }
    
    public static void main(String[] args) {
        Banker ob = new Banker();
        
        ob.method("Kamal Uddin",6090,"Chandpur",55);
        ob.method("Jamal Uddin",8150,"Chankharpul",43);
        ob.method("Karim Uddin",5090,"Dhaka",65);
        ob.method("Bashir Uddin",1090,"Comilla",50);
        
    }
    
}
