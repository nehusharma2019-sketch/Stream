import java.util.*;
import java.util.stream.*;

public class map5 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));

        List<String> result = list.stream().map(s -> "Item-" + s).toList();

        System.out.println(result);
    }
}