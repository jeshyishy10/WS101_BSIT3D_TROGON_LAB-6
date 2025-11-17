void main() {
    Scanner scanner = new Scanner(System.in);

    IO.println("=== Fibonacci Series Program ===");
    IO.print("Enter how many terms of Fibonacci series you want: ");
    int n = scanner.nextInt();

    IO.println("\nFibonacci series up to " + n + " terms:");


    if (n >= 1) {
        IO.print("0");
    }
    if (n >= 2) {
        IO.print(" 1");
    }


    long first = 0;
    long second = 1;

    for (int i = 3; i <= n; i++) {
        long next = first + second;
        IO.print(" " + next);
        first = second;
        second = next;
    }

    IO.println();
    scanner.close();
}