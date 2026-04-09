import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter15 {
    public static void main(String[] args){
        List<Integer> numbers=Arrays.asList(10,15,20,25,30,11,17,16);
        numbers.stream().filter(n -> n > 15 && n % 2 == 0).forEach(n -> System.out.print(n + " "));
    }

}


