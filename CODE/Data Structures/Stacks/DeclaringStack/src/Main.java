import java.util.Stack;
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Stack<String> stack = new Stack<String>();



        //add items to stack
        stack.push("Minecraft");
        stack.push("Skyrim");
        stack.push("Doom");
        stack.push("Borderlands");
        stack.push("FFVII");

        //check if stack is empty
        System.out.println(stack.empty());

        //print out the stack
        System.out.println(stack);

        //remove item from stack
        stack.pop();

        System.out.println(stack);

        //pop and assign top element of the stack
        String topGame = stack.pop();
        System.out.printf("top game (now removed): %s%n", topGame);
        System.out.println(stack);

        //peak the top element
        System.out.printf("top element is: %s%n", stack.peek());

        //search stack
        String item = "Minecraft";
        int pos = stack.search(item);

        if (pos != -1) {
            System.out.println(item + " is found at level " + pos);
        }
        else {
            System.out.println(item + " is not on the stack.");
        }
    }
}