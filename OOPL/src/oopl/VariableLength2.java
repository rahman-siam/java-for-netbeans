
package oopl;

public class VariableLength2 {
    
    void m(int...a){
        int sum=0;
       for (int i : a) { //ekhane i mane array value
            sum+=i;
    }
        System.out.println("Sum is: "+sum);
    }
    public static void main(String[] args) {
        VariableLength2 ob = new VariableLength2();
        ob.m(78,434,78,32454);
        ob.m(10,20);
        ob.m(5,7,20);
        ob.m(10,20,3,4);
        ob.m(5);
    }
}
