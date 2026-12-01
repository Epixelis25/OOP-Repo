package Basics;
public class Welcome2 {
    static void welcomeMessage(String name) {
        System.out.println("Welcome to Java, " + name);
    }

    public static void main(String[] args) {
        String name = "Lex";
        welcomeMessage(name);
    }
}

