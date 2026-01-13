package Lanbda;

public class Lambda {
    public static void main(String[] args) {
//        A a=()->"rohit";
//        A s=()->"raju";
//        System.out.println(s.Showname());

        Runnable firstname=()->{
            for (int i=1;i<=10;i++){
                System.out.println("Rohit "+i);
            }
        };
        Thread thread=new Thread(firstname);
        thread.run();
        Runnable lastname=()->{
            for (int i=1;i<=10;i++){
                System.out.println("Yadav "+i);
            }
        };
        Thread thread1=new Thread(lastname);
        thread1.run();
    }
}
