void main() {

    Scanner scanner = new Scanner(System.in);

    IO.println("===Personal Greetings!!===");


    IO.print("Enter your name: ");
    String name = scanner.nextLine();


    IO.print("Enter your age: ");
    int age = scanner.nextInt();


    IO.println("\nHello " + name + "!");
    IO.println("You are " + age + " years old.");
    IO.println("Have Fun!");


    scanner.close();
}
