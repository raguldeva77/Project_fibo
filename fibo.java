public class fibo {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide number of terms");
            return;
        }

        int n = Integer.parseInt(args[0]);

        int a = 0, b = 1;
        System.out.print("Fibonacci: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
