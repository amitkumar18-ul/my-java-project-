class Fibo {
    int n;

    Fibo(int x) {
        n = x;
    }

    void findFibo() {
        int f0 = 0, f1 = 1, f2;

        System.out.println("Fibonacci series:");

        for (int i = 0; i < n; i++) {
            System.out.print(f0 + " ");
            f2 = f0 + f1;
            f0 = f1;
            f1 = f2;
        }
    }

    public static void main(String args[]) {
        Fibo obj = new Fibo(10);
        obj.findFibo();
    }
}
