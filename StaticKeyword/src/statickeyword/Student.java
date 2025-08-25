
package statickeyword;

public class Student {
    
    String name;
    int id;
    
    static String university="DIU";
    
    Student(String n,int i){
        name=n;
        id=i;
    }
    
    
    void m1(){
        System.out.println("Name is: "+name);
        System.out.println("Id is: "+id);
        System.out.println("University name: "+university);
        System.out.println("\n ");
    }
    
    public static void main(String[] args) {
        Student ob1 = new Student("Siam",8);
        ob1.m1();
        Student ob2 = new Student("ratul",9);
        ob2.m1();
    }
}


