
package lab_5;

public class Overload2 {
    void method(int a,int b){
        System.out.println(a+b);
    }
    void method(int a,float b,double c,int d){
        System.out.println(a+b+c+d);
    }
    void method(int a,int b,int c){
        System.out.println(a+b+c);
    }
    
    public static void main(String[] args) {
        Overload2 ob = new Overload2();
        
        ob.method(89,78);
        ob.method(9,7.06f,89.0,6);
        ob.method(9,43,75);
        
    }
}
