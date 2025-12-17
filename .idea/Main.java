public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from both main branch and feature branch!");
        greetUser();
    }

    public static void greetUser() {
        String message = "Welcome from both branches!";
        System.out.println(message);
    }
}
