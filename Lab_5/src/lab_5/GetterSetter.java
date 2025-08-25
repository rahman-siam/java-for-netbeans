
package lab_5;

public class GetterSetter {
    
    private int a;
    
    public void setA(int a) {
        this.a = a;
    }

    public int getA() {
        return a;
    }

    public static void main(String[] args) {
        GetterSetter ob = new GetterSetter(); 
        ob.setA(97);
        System.out.println(ob.getA());
    }
}
