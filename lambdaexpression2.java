import java.util.function.*;
public class lambdaexpression2 {
    public static void main(String[] args) {
        Function<Integer,Integer>odd = num->{
            int re = num;
            return num%2;
        };
        int a = odd.apply(13);
        if(a == 0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
}
