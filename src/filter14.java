import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter14 {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("Java","Python","Go","Ruby");
        str.stream().filter(s -> s.contains("o")).forEach(s -> System.out.print(s + " "));
    }
}
