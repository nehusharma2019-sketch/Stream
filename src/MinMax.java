
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MinMax {
    public static void main(String[]args){
        List<Integer> list=Arrays.asList(25,65,43,17,90);
        Optional<Integer> result=list.stream().min((a, b)->a-b);
        result.ifPresent(System.out::println);
        
    }
}
