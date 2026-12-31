import java.util.function.Consumer;
public class lambdaexpression {
    public static void main(String[] args){
        Consumer<String> display = name -> {
            System.out.println("StudentName:" + name);
        };
        display.accept("Soorayadi soorya");
    }    
}

