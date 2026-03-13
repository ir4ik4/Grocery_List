import java.util.ArrayList;

/*
 This class is a simple test class.
 It is NOT using JUnit yet – this is my first step into testing.

 The goal here is to manually verify that my logic works correctly
 without using Scanner or user input.

 I call my real methods with fixed input
 and then check the results using simple conditions.
*/
public class Grocery_Test {

    public static void main(String[] args) {

        // Create a new list that will be used only for testing
        ArrayList<String> list = new ArrayList<>();

        /*
         TEST 1: Adding items
         - Should add unique items
         - Should ignore duplicates (case-insensitive)
         - Should ignore empty values
        */
        GroceryUtils.addItemsFromLine(list, "Milk, bread, milk,  , Cheese");

        assertTrue(list.size() == 3, "Expected 3 unique items after adding");
        assertTrue(GroceryUtils.containsIgnoreCase(list, "milk"), "Milk should exist");
        assertTrue(GroceryUtils.containsIgnoreCase(list, "bread"), "Bread should exist");
        assertTrue(GroceryUtils.containsIgnoreCase(list, "cheese"), "Cheese should exist");

        /*
         TEST 2: Removing items
         - Should remove items ignoring case
         - Should not crash if item does not exist
        */
        GroceryUtils.removeItemsFromLine(list, "BREAD, egg");

        assertTrue(!GroceryUtils.containsIgnoreCase(list, "bread"),
                "Bread should be removed");
        assertTrue(GroceryUtils.containsIgnoreCase(list, "milk"),
                "Milk should still be in the list");

        // If the program reaches this line, all tests passed
        System.out.println("All tests passed successfully!");
    }

    /*
     Simple helper method to simulate assertions.
     If the condition is false, the program stops with an error.
     This helps me quickly see when something is broken.
    */
    static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new RuntimeException("TEST FAILED: " + message);
        }
    }
}