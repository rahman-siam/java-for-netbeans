
package statickeyword;


public class StaticVariable {
    static String name="Tamim Iqbal";
    int id;
    String address;
   void m1(int i,String a){
       address=a;
       id=i;
       
   }
   void m2(){
       System.out.println("Name is: "+name);
       System.out.println("Address is: "+address);
       System.out.println("Id is: "+id);
   }
    
    public static void main(String[] args) {
      StaticVariable ob=new StaticVariable(); 
      ob.m1(23,"Abaler Bari");
      ob.m1(89,"Chabaler Bari");
      ob.m1(78,"Taler Bari");
      ob.m2();
    }
    
}
