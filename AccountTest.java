public class AccountTest {
    public static void main(String[] args) {
        // membuat object 
        savingaccount2 account1 = new savingaccount2();
        account1.name = "jasmine";
        account1.balance = 2000.0;
        account1.interestRate = 0.3;
        savingaccount2 account2 = new savingaccount2();
        account2.name = "abel";
        account2.balance = 300.0;
        account2.interestRate = 0.01;
        // menampilkan object
        account1.displayCustomer();
        account2.displayCustomer();   
    }
}
