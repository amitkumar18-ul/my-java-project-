class Command {
    int n=8;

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
		int size= args.length;
		System.out.print("Size of args[] "+size);
		System.out.print("Arguments are");
		 for (int i = 0; i < size; i++) 
            		System.out.print(args[i]+" ");
                


		Command obj = new Command();
        		obj.findFibo();
    }
}
