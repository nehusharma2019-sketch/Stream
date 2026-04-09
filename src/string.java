import java.util.Arrays;
import java.util.List;

public class string{
    public static void main(String[]args){
        List<String>list = Arrays.asList("java","python","api");
        String result = list.stream().reduce("",(a,b)->a+b);
        System.out.println(result);
    }
}
