import java.util.Scanner;

interface A{
    int add(int a,int b);
    int mul(int a, int b);
}

interface B extends A{
    int div (int a, int b);
    int add(int a, int b, int c);
}

class interface1 implements B{
   public int add(int a,int b){
        return (a+b);
    }

    public int mul(int a,int b){
        return (a*b);
    }

    public int div(int a,int b){
        return (a/b);
    }
    
    public int add(int a,int b, int c){
        return (a+b+c);
    }

    public static void main(String args[]){
        System.out.println("Inside main");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers: ");
        int x= sc.nextInt();
        int y= sc.nextInt();
        int z= sc.nextInt();

        interface1 b=new interface1();

        int result = b.add(x,y);
        System.out.println("ADD: "+ result);
        int result2 = b.mul(x,y);
        System.out.println("Mul: "+ result2);
        int result3 = b.div(x,y);
        System.out.println("DIv: "+ result3);
        int result4 = b.add(x,y,z);
        System.out.println("ADD 3: "+ result4);


    }

}