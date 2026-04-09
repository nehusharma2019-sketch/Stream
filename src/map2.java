import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


public class map2 {
    public static void main(String[]args){
        List<Integer> numbers=Arrays.asList(1,2,3,4);
        List<Integer> squares = numbers.stream().map(n -> n * n).toList();

        System.out.println("Squares: " + squares);
    }
}

