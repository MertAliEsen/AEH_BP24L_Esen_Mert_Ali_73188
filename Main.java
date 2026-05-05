public class Main {
    public static void main(String[] args) {
        // 1000 PLN for starting and example details
        Account acc = new Account("PL12345", 1000.0, "Mert", "mert@mail.com", "123456789");
        // accoujnt 
        acc.withdraw(900.0);
        acc.deposit(250.0);
        acc.withdraw(50.0);
        acc.withdraw(500.0);
    }
}