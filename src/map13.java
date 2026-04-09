import java.util.Arrays;
import java.util.List;


public class map13 {
    public static void main(String[]args){
        List<String> numbers=Arrays.asList("java","Neha","Shreyans");
        List<Integer> strNumbers = numbers.stream().map(n->n.hashCode()).toList();

        System.out.println("Stringlist " + strNumbers);
    }
}


