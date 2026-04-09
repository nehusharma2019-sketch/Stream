import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter13 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,20,20,30,30);
        numbers.stream().distinct().filter(n -> n > 15).forEach(n -> System.out.print(n + " "));
    }
}