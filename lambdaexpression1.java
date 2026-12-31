import java.util.ArrayList;
public class lambdaexpression1 {
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("ABC");
        names.add("CDE");
        names.add("XYZ");
        names.forEach(name -> System.out.println(name));
    }
}
