

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        List<Integer> data = Arrays.asList(23, 45, 12, 56, 78, 90);

        Stream<Object> info = Stream.of(23, 45, 67, 89, 23, 45, 34.46, "Info");

        ArrayList<Integer> list = new ArrayList<>();

        list.add(73);
        list.addAll(data);

        System.out.println(list);
        list.stream().filter(n->n>50 && n<70).forEach((value)->System.out.print(value+" "));
        //list.stream().filter((n)->{return n>50;}).forEach((value)->System.out.print(value+" "));
        System.out.println();

//        Stream<Integer> listStream = data.stream();
//       list.stream().filter((n)->n>60).forEach(System.out::println);
    }
}
