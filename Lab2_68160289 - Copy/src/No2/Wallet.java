package No2;

public class Wallet {
    int balance;

    Wallet(){
        balance = 0;
    }

    public Wallet(int balance) {
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }
    void putMoney (int money){
        balance += money;
    }

    void getMoney (int money){
        if (balance - money < 0){
            System.out.println("money ไม่พอนะจ๊ะ");
        }else {
            balance -= money;
        }
    }
}
