class myThread extends Thread{

    public void run(){
        System.out.println("thread is running");
    }

}


//runnable interface
class MyTask implements Runnable {

    public void run() {
        System.out.println("Thread is running");
    }
}



public class thread {

    public static void main(String[] args){
        myThread t1 = new myThread();

        t1.start();

        MyTask task = new MyTask();

        Thread t2 = new Thread(task);

        t2.start();
    }

}



