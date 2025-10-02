public class constructor_with_param_student {
    int reg_no;
    String name;
    String stream;

    //
    constructor_with_param_student(int reg, String name1, String stream1)
    {
        reg_no=reg;
        name=name1;
        stream=stream1;
        System.out.println("In the constructor with arguments of students... and the data is " + reg_no + "," + name +"," + stream);
    }
    public void fn(){
        System.out.println("Inside fn" + this.name);
    }

    public static void main (String args[])
    {
        constructor_with_param_student student1 = new constructor_with_param_student(10,"Shr","Bio");
        constructor_with_param_student student2 = new constructor_with_param_student(12,"ar","MAT");
        student1.fn();
        student2.fn();
    }
}