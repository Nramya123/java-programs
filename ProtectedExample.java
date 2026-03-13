
package pack5;
public class ProtectedExample {
    protected int x = 100;
    protected void display() {
        System.out.println("Value of x = " + x);
    }
}
package pack6;
public class ProtectedEx {
    public static void main(String[] args) {
        ProtectedExample obj = new ProtectedExample();
        System.out.println("Accessing protected variable: " + obj.x);
        obj.display();
    }
}

