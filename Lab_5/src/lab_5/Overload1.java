
package lab_5;

public class Overload1 {
    void method(int a,int b){
        System.out.println(a+b);
    }
    void method(int a,float b){
        System.out.println(a+b);
    }
    void method(int a,int b,int c){
        System.out.println(a+b+c);
    }
    
    public static void main(String[] args) {
        Overload1 ob = new Overload1();
        
        ob.method(89,78);
        ob.method(9,7);
        ob.method(9,7.06f);
        ob.method(9,43,75);
        
    }
}