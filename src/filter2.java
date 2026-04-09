import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter2 {
    public static void main(String[] args){
        List<String> str=Arrays.asList("Amit","Ravi","Anil","Vikash","Ashok","Rahul");
        str.stream().filter(s -> s.startsWith("A")).forEach(s -> System.out.print(s + " "));
    }
}



