import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


public class mapexample {
    public static void main(String[]args){
        List<Integer> marks=Arrays.asList(10,20,55,37);
        ArrayList<Integer>list=new ArrayList<Integer>();
        list.addAll(marks);
        System.out.println(list);
        List<Integer> grace5=list.stream().filter(n->n<40).map(mark->mark+5).toList();
        System.out.println(grace5);
    }
}
