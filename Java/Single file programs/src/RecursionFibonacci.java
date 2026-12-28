public class RecursionFibonacci {
    static void main() {
        for(int i=1; i<=1000; i++) {
            System.out.printf("%d %d\n", i, fibonacciNumber(i));
        }
    }
    static int fibonacciNumber(int n){
        if (n == 1){
            return 0;
        }
        if (n == 2){
            return 1;
        }
        return fibonacciNumber(n - 1) + fibonacciNumber(n-2);
    }
}
