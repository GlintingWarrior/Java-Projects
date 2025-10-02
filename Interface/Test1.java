interface A{
    void methodA();
}

interface B{
    void methodB();
}

interface C{
    void methodC();
}

interface D extends A,B{
   void methodD();
}

class Test implements D{
    public void methodA(){
        System.out.println("Inside MEthod A");
    }

    public void methodB(){
        System.out.println("Inside MEthod B");
    }

    public void methodD(){
        System.out.println("Inside MEthod D");
    }
}
public class Test1 implements A,B,C{
    public void methodA(){
        System.out.println("Inside MEthod A");
    }

    public void methodB(){
        System.out.println("Inside MEthod B");
    }

    public void methodC(){
        System.out.println("Inside MEthod C");
    }

    public static void main (String args[]){
        System.out.println("Inside main");
        Test1 test = new Test1();
        test.methodA();
        test.methodB();
        test.methodC();

        Test tt=new Test();
        tt.methodA();
        tt.methodB();
        tt.methodD();
    }

}