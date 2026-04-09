import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


public class map3 {
    public static void main(String[]args){
        List<String> languages=Arrays.asList("Java","Python","c");
        List<Character> firstchar = languages.stream().map(str->str.charAt(0)).toList();

        System.out.println("Firstcharacters " + firstchar);
    }
}

