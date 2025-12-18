package No2;

public class Person {
    String firstname;
    String lastname;
    Wallet myWallet;

    Person() {
        firstname = "Unknow";
        lastname = "Unknow";
        myWallet = new Wallet();
    }
    public Person(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
        myWallet = new Wallet();
    }
    int checkMoney() {
        return myWallet.getBalance();
    }
    void useMoney(int money){
        myWallet.getMoney(money);
    }

    void saveMoney(int money){
        myWallet.putMoney(money);
    }
    void changeNewWallet(Wallet wallet){
        wallet.putMoney(myWallet.getBalance());
    }
    void info(){
        System.out.println("Name : "+firstname+" "+lastname);
        System.out.println("Wallet : "+myWallet.getBalance());
    }
}
