package animals;
import animals.Animal;

public class Mammal implements Animal{
    public void eat(){
        System.out.println("Inside eat");

    }

    public void travel(){
        System.out.println("Inside travel");

    }

    public void test(){
        System.out.println("Inside Test");

    }

    public static void main(String args[]){
        Mammal m= new Mammal();
        m.eat();
        m.travel();
        m.test();

    }
}