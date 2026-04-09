import java.util.Arrays;
import java.util.List;

public class odd {
    public static void main(String[]args){
        List<Integer>list = Arrays.asList(11,12,34,34,45,67);
        int sumodd = list.stream().reduce(0, (sum, num) -> sum + (num % 2 != 0 ? num : 0));
        System.out.println("sum of odd numbers" + sumodd);
    }
}
