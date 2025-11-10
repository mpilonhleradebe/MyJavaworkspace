import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static void addText(Stack<String> mainText, String textToAdd) {
        mainText.push(textToAdd + " ");
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void displayEditor(Stack<String> mainText, String message) {
        clearScreen();

        StringBuilder sb = new StringBuilder();
        mainText.forEach(sb::append);

        System.out.println("==============================");
        System.out.println("📝 TEXT EDITOR (Stack Version)");
        System.out.println("==============================");
        System.out.println("Current Text:");
        System.out.println(sb.length() > 0 ? sb.toString() : "(empty)");
        System.out.println();

        // Display status message if present
        if (message != null && !message.isEmpty()) {
            System.out.println("✨ " + message);
            System.out.println();
        }

        System.out.println("1️⃣  Add Text");
        System.out.println("2️⃣  Undo");
        System.out.println("3️⃣  Redo");
        System.out.println("0️⃣  Exit");
        System.out.println("==============================");
    }

    private static void waitForEnter(Scanner sc) {
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }

    public static void main(String[] args) {
        Stack<String> mainText = new Stack<>();
        Stack<String> redoStack = new Stack<>();

        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        String statusMessage = "Welcome! Start by adding some text.";

        while (!exit) {
            displayEditor(mainText, statusMessage);
            statusMessage = ""; // Clear message after displaying once

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("\nEnter text to add: ");
                    String textToAdd = sc.nextLine();

                    if (!textToAdd.trim().isEmpty()) {
                        addText(mainText, textToAdd);
                        redoStack.clear();
                        statusMessage = "✅ Text added successfully!";
                    } else {
                        statusMessage = "⚠️  No text entered.";
                    }
                    break;

                case "2":
                    if (!mainText.isEmpty()) {
                        String undone = mainText.pop();
                        redoStack.push(undone);
                        statusMessage = "↩️  Undo successful!";
                    } else {
                        statusMessage = "⚠️  Nothing to undo.";
                        waitForEnter(sc);
                    }
                    break;

                case "3":
                    if (!redoStack.isEmpty()) {
                        String redone = redoStack.pop();
                        mainText.push(redone);
                        statusMessage = "↪️  Redo successful!";
                    } else {
                        statusMessage = "⚠️  Nothing to redo.";
                        waitForEnter(sc);
                    }
                    break;

                case "0":
                    clearScreen();
                    System.out.println("==============================");
                    System.out.println("👋 Exiting Text Editor...");
                    System.out.println("==============================");
                    System.out.println("Final Text:");
                    StringBuilder finalText = new StringBuilder();
                    mainText.forEach(finalText::append);
                    System.out.println(finalText.length() > 0 ? finalText.toString() : "(empty)");
                    System.out.println("\nGoodbye!");
                    exit = true;
                    break;

                default:
                    statusMessage = "⚠️  Invalid option. Please choose 0-3.";
                    waitForEnter(sc);
            }
        }

        sc.close();
    }
}