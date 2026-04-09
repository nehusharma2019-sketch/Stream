import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;


public class map1 {
    public static void main(String[]args){
        List<String> names=Arrays.asList("Rahul","Amit","Sachin");
        List<String> upperNames = names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());

        System.out.println("Uppercase Names: " + upperNames);
    }
}
