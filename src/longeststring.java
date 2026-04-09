import java.util.Arrays;
import java.util.List;

public class longeststring {
    public static void main(String[]args){
        List<String> list = Arrays.asList("NIMISH","LOVE","SHRADDHA","FIRSTNIGHTTOGETHER");
        String bhadwa=list.stream().reduce("",(a,b)->a.length() > b.length()?a:b);
        System.out.println(bhadwa);
    }
}
