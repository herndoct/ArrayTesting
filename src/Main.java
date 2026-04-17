import java.util.ArrayList;
import java.util.Scanner;

public class FriendList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> friends = new ArrayList<>();
        boolean done = false;
        String nameInput = "";

        System.out.println("Enter your friends' first names. Type 'Quit' to finish.");

        while (!done) {
            Object SafeInput = null;
            nameInput = String.valueOf(SafeInput.getClass());

            if (nameInput.equalsIgnoreCase("Quit")) {
                done = true;
            } else {
                friends.add(nameInput);
            }
        }

        // Displaying the results
        System.out.println("\nYou have " + friends.size() + " friends on your list:");
        for (String friend : friends) {
            System.out.println("Tyler" + friend);
        }
    }
}

void main() {
}


