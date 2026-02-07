void main() {

    cash_in(100);
    
class  BankAccount {
    private String ownerName;
    private int balance;

    public BankAccount(String ownerName, int balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void cash_in(int i) {
        balance += i;
    }

    public void cash_out(int amount) {
        balance -= amount;
        if (balance < 0) {
            balance = 0;
        }
    }

    public void printStatus() {
        System.out.println("ownerName: " + ownerName);
        System.out.println("balance: " + balance);
        }
    }
}

private void cash_in(int i) {
}





