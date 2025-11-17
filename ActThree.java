void main() {
    Scanner scanner = new Scanner(System.in);

    IO.println("=== Array Sum and Average Program ===");


    int[] numbers = new int[5];

    IO.println("Please enter 5 numbers:");

    // Read 5 numbers from user
    for (int i = 0; i < 5; i++) {
        IO.print("Enter number " + (i + 1) + ": ");
        numbers[i] = scanner.nextInt();
    }


    int sum = 0;
    for (int i = 0; i < 5; i++) {
        sum += numbers[i];
    }


    double average = (double) sum / 5;


    IO.println("\n--- Results ---");
    IO.print("Numbers entered: ");
    for (int i = 0; i < 5; i++) {
        IO.print(numbers[i]);
        if (i < 4) {
            IO.print(", ");
        }
    }
    IO.println("\nSum: " + sum);
    IO.println("Average: " + average);

    scanner.close();
}