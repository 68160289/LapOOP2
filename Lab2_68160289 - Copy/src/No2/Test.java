package No2;

public class Test {
    public static void main(String[] args) {
        Person jame = new Person("Jame","Smith");
        jame.info();
        System.out.println();

        System.out.println("save money 1000");
        jame.saveMoney(1000);
        jame.info();
        System.out.println();

        System.out.println("use money 200");
        jame.useMoney(200);
        jame.info();
        System.out.println();

        System.out.println("change wallet");
        Wallet chap = new Wallet();
        jame.changeNewWallet(chap);
        jame.info();
        System.out.println();

    }
}
