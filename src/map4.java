import java.util.Arrays;
import java.util.List;


public class map4 {
    public static void main(String[]args){
        List<Integer> numbers=Arrays.asList(10,20,30);
        List<String> strNumbers = numbers.stream().map(n->String.valueOf(n)).toList();

        System.out.println("Stringlist " + strNumbers);
    }
}


