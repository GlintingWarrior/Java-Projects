class MyThread extends Thread{
    public void run(){
        for (int i=1;i<=5;i++){
            System.out.println("Thread"+ Thread.currentThread().getId()+" i="+i);
        }
    }
}

public class Test1{
    public static void main(String args[]){
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t3.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t1.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}