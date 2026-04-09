import java.util.Arrays;
import java.util.List;

public class streamRed {
    public static void main(String[]args){
        List<Integer>list = Arrays.asList(11,12,34,34,45,67);
        long result = list.stream().reduce(1,(a,b)->a>b?a:b);
        System.out.println(result);
    }
}
