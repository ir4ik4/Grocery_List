import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

enum Action {
    EXIT,
    ADD,
    REMOVE,
    SHOW_LIST
}

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<String> groceryList = new ArrayList<>();
        boolean flag = true;
        while (flag) {
            printMenu();
            int choice = Integer.parseInt(input.nextLine().trim());
            Action action = Action.values()[choice];
            switch (action) {
                case EXIT -> flag = false;
                case ADD -> addItems(groceryList);
                case REMOVE -> removeItems(groceryList);
                case SHOW_LIST -> showShoppingList(groceryList);
                default -> System.out.println("Invalid choice");
            }

        }

    }


    static void addItems(ArrayList<String> list) {

        // Ask the user to enter items
        System.out.println("Add item(s), separated by commas: ");

        // Read the whole line from the console
        String item = input.nextLine();

        // Split the input into individual items using comma as separator
        String[] items = item.split(",");

        // Loop through each entered item
        for (String s : items) {

            // Remove extra spaces from start and end
            String trimmed = s.trim();

            // If user typed something like ", , ," → skip empty items
            if (trimmed.isEmpty()) {
                continue;
            }

            // Flag to check if item already exists in the list
            boolean exists = false;

            // Loop through items already in the list
            for (String existing : list) {

                // Compare ignoring letter case (Milk == milk)
                if (existing.equalsIgnoreCase(trimmed)) {
                    exists = true;
                    break; // Stop checking once duplicate is found
                }
            }

            // If duplicate found → inform user
            if (exists) {
                System.out.println("Found duplicate item: " + trimmed);
            }
            // Otherwise → add the new item to the list
            else {
                list.add(trimmed);
            }
        }
    }

    static void removeItems(ArrayList<String> list) {
        System.out.println("Remove item(s), separated by commas: ");
        String item = input.nextLine();
        String[] items = item.split(",");
        for (String s : items) {
            String trimmed = s.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            boolean removed = false;
            // Loop through the list to find item case-insensitively
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equalsIgnoreCase(trimmed)) {
                    list.remove(i);   // remove by index
                    removed = true;
                    break;
                }
            }
            if (!removed) {
                System.out.println("Item not found: " + trimmed);
            }
        }
    }

    static void printMenu () {
        String textBlock = """
                    Available actions:
                    1 - Add items (comma separated)
                    2 - Remove items (comma separated)
                    3 - Show list
                    0 - Exit
                    Enter action:""";

        System.out.println(textBlock);
    }

    static void showShoppingList(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("Shopping list is empty");
            return;
        }

        list.sort(Comparator.naturalOrder());

        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }
}

/*  “I built a small console-based grocery list
application in Java as part of my learning.
It allows users to add and remove items using
comma-separated input,
prevents duplicates in a case-insensitive way, and
uses a menu-driven loop.
I focused on clean control flow, input handling,
and working with collections.
I used an enum to represent menu actions instead
of magic numbers,
which makes the code safer and more readable”
*/
