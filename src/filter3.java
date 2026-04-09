import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class filter3 {
    public static void main(String[] args){
        List<Integer> list=Arrays.asList(10,60,45,90,30,24,50,58);
        list.stream().filter(n->n>50 && n<60).forEach((value)->System.out.print(value+" "));
    }
}

