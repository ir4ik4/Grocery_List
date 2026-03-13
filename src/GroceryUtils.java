import java.util.ArrayList;

public class GroceryUtils {

    public static void addItemsFromLine(ArrayList<String> list, String line) {
        String[] items = line.split(",");

        for (String s : items) {
            String trimmed = s.trim();
            if (trimmed.isEmpty()) continue;

            boolean exists = false;
            for (String existing : list) {
                if (existing.equalsIgnoreCase(trimmed)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                list.add(trimmed);
            }
        }
    }

    public static void removeItemsFromLine(ArrayList<String> list, String line) {
        String[] items = line.split(",");

        for (String s : items) {
            String trimmed = s.trim();
            if (trimmed.isEmpty()) continue;

            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equalsIgnoreCase(trimmed)) {
                    list.remove(i);
                    break;
                }
            }
        }
    }

    public static boolean containsIgnoreCase(ArrayList<String> list, String target) {
        for (String s : list) {
            if (s.equalsIgnoreCase(target)) return true;
        }
        return false;
    }
}