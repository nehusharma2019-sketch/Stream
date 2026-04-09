import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter5 {
    public static void main(String[] args){
        List<Integer> numbers=Arrays.asList(3,4,8,9,1,5,4,16);
        numbers.stream().filter(n -> n % 2 != 0).forEach(n -> System.out.print(n + " "));    }

}
