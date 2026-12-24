abstract class Abstractio {
    double payment;

    Abstractio(double payment) {
        this.payment = payment;
    }

    abstract void payment();
}

class Upi_payment extends Abstractio {
    Upi_payment() {
        super(150507.00);
    }

    @Override
    void payment() {
        System.out.println("Amount :" + payment);
        System.out.println("Payment Type : UPI Payment");
    }
}

class Creditcard extends Abstractio {
    Creditcard(double payment) {
        super(payment);
    }

    @Override
    void payment() {
        System.out.println("Creditcard amount:" + payment);
        System.out.println("Creditcard Payment Unsuccessful");
    }
}

class NetBanking extends Abstractio {
    NetBanking(double payment) {
        super(payment);
    }

    @Override
    void payment() {
        System.out.println("NetBanking Amount:" + payment);
        System.out.println("NetBanking Payment Unsuccessful");
    }
}

public class Abst {
    public static void main(String[] args) {
        Abstractio u = new Upi_payment();
        Abstractio c = new Creditcard(5000.00);
        Abstractio n = new NetBanking(2500.00);

        u.payment();
        c.payment();
        n.payment();
    }
}
