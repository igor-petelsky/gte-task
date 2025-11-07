package helpers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortHelper {

    public static boolean isSortAscending(List<String> items) {
        if (items.isEmpty()) {
            throw new AssertionError("The list is empty");
        }
        List<String> copyOfList = new ArrayList<>(items);
        System.out.println(items);
        Collections.sort(copyOfList);
        return items.equals(copyOfList);
    }
}
