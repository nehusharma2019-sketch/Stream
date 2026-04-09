import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class map15 {
    public static void main(String[]args){
        List<Integer> numbers=Arrays.asList(1,2,3,4);
        ArrayList<Integer>list=new ArrayList<Integer>();
        list.addAll(numbers);
        System.out.println(list);
        List<Boolean> evenbool = list.stream().map(num->num%2==0).toList();

        System.out.println(evenbool);
    }
}


