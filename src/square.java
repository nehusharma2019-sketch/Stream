import java.util.Arrays;
import java.util.List;

public class square {
    public static void main(String[]args){
        List<Integer> list = Arrays.asList(1,2,3,4);
        int square = list.stream().reduce(0,(a,b)->a+b*b);
        System.out.println(square);
    }
}

