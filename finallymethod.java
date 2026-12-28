public class finallymethod {
      public static void main(String[] args) {
        try{
            int result=10/0;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("cannot find by zero");
        }
        finally{
            System.out.println("program completed");
        }
        System.out.println("stop");
    }
}
