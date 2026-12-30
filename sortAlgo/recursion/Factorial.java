package sortAlgo.recursion;

public class Factorial {

    public static void main(String[] args) {

       int fact =  fact(4);
       IO.println(fact);

    }

    private static int fact(int i) {

        if (i > 0) {
            return i * fact(i-1);
        }
       return 1;
    }
}
