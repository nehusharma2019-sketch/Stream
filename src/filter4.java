import java.util.*;
import java.util.stream.*;

public class filter4{
    public static void main(String[] args) {

        List<String> list = Arrays.asList("java", "python", "c", "react", "c#", "nextjs", "nodejs");


        list.stream().filter(s -> s.length() > 4).forEach(s -> System.out.print(s + " "));
    }
}