class A{
    int num=10;

    void display(){
        System.out.println("Hi Team this is A");
    }
}
class B extends A {
    int numB=20;

    void show(){
        System.out.println("Hi this is B");

    }
}

public class CodeTest{
    public static void main(String[] args){
        B obj = new B();

        obj=display();
        System.out.println("Value of A "+ obj.num);

        obj.show();
        System.out.println("Value from B "+ obj.numB);
    }
}