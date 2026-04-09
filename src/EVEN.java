import java.util.Arrays;
import java.util.List;

public class EVEN {
    public static void main(String[]args){
        List<Integer>list = Arrays.asList(11,12,34,34,45,67);
        int sumEven = list.stream().reduce(0, (sum, num) -> sum + (num % 2 == 0 ? num : 0));
        System.out.println("sum of even numbers" + sumEven);
    }
}
