
package oopl;


public class VariableLength {
    
    void m(int...a){
        int sum=0;
        for (int i=0; i<a.length ;i++){ //ekhane i mane index value
            sum+=a[i];
        }
        System.out.println("sum="+sum);
    }
    
    public static void main(String[] args) {
        VariableLength ob=new VariableLength();
        ob.m(10,20);
        ob.m(5,7,20);
        ob.m(10,20,3,4);
        ob.m(5);
    }
    
}


