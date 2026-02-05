package Interfaces;
 
interface FirstInterface {
    void myMethod();
}
 
interface SecondInterface {
    void myOtherMethod();
}
 
public class InterfacesDemo implements FirstInterface, SecondInterface {
 
    @Override
    public void myMethod() {
        System.out.println("Enter some text...");
    }
 
    @Override
    public void myOtherMethod() {
        System.out.println("Enter some other text...");
    }
 
    public static void main(String[] args) {
        InterfacesDemo myObj = new InterfacesDemo();
        myObj.myMethod();
        myObj.myOtherMethod();
    }
}
 