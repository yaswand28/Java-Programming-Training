abstract class abstraction1{
    double payment;
    abstraction1(double payment){
        this.payment=payment;
    }
    abstract void payment();
}   
class Upi_payment extends abstraction1{
    Upi_payment(){
        super(150507.00);
    }
    @Override
    void payment(){
        System.out.println("Amount :" + payment);
        System.out.println("Payment Type : UPI Payment");
    }
}
class Creditcard extends abstraction1{
    Creditcard(double payment){
        super(payment);
    }
    @Override
    void payment(){
        System.out.println("Creditcard amount:" + payment);
        System.out.println("Creditcard Payment Unsuccessful");
    }
}
class NetBanking extends abstraction1{
    NetBanking(double payment){
        super(payment);
    }
    @Override
    void payment(){
        System.out.println("NetBanking Amount:" + payment);
        System.out.println("NetBanking Payment Unsuccessful");
    }
}
public class abstraction1{
    public static void main(String[] args){
        Upi_payment u = new Upi_payment();
        Creditcard c = new Creditcard();
        NetBanking n = new NetBanking();
        u.payment();
        c.payment();
        n.payment();
    }
}