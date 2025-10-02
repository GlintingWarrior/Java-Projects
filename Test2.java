final class B{
    public void fn(){
        System.out.println("Inside fn@");
    }

}


public final class Test2 extends B{
    public void fn(){
        System.out.println("Inside fn");
    }

    public static void main (String args []){
        System.out.println("Inside mail method");
    }
}