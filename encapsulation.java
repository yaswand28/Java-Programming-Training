class BankAccount {
    private double balance;
    public void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        }else{
            System.out.println("Invalid Deposit Amount");
        }
    }
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount Withdrawn :" + amount);
        }else{
            System.out.println("Insufficient amount");
        }
    }
    public void displayBalance(){
        System.out.println("Current Balance: " + balance);
    }
     public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(5000);
        account.withdraw(2000);
        account.displayBalance();
        }
    }
