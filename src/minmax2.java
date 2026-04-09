import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class minmax2 {
    public static void main(String[]args){
        List<Integer> list= Arrays.asList(10,20,5,40,15);
        Optional<Integer> result=list.stream().max((a, b)->a-b);
        result.ifPresent(System.out::println);
    }
}

