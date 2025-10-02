class A {
    public int jj= 1000;
    protected int tt =200;
    private int kk =3000;
    int i;
    String name;
    A(){
        
    }
    A(int i){
        this.i = i;
        System.out.println("This is A int");
    }
    A(String name){
        this.name = name;
        System.out.println("This is A string");
    }

    public void fn(){
        System.out.println("Inside fn");
    }
}

public class Test1 {
    Test1 (){
        System.out.println("Inside construct==or");
    }
    public static void main(String args[]){
        System.out.println("Hi Team");

        A a=new A();
        a.fn();

        A a1 = new A(10);
        A a2 = new A("Shreekesh");

        System.out.println(a.jj);
        System.out.println(a.tt);
        //System.out.println(a.kk);
    }
    public final class Test2 extends A{
    public void f1(){
        System.out.println("Inside f1");
    }
}
}