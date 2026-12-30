package sortAlgo.recursion;

public class CallStackUnderstanding {

    public static void main(String[] args) {

        f1(10);

    }

    private static void f1(int i) {

        if (i > 0) {
            f1(i - 1);
        }
        IO.println(i);// will never reach the statement until i>0 condition breaks, 
                      // when condition breaks i will be 0; hence it will print 0 & the stack pointer will next method from
                      // call stack which has i=1 so it will print 1 & so till 10 very first menthod
                      // of we call from main
    }

}
