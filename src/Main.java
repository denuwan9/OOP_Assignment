import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CashOnDelivery cod = new CashOnDelivery(1500, "LKR", "No. 123, Colombo, Sri Lanka");
        BankTransfer bankTransfer = new BankTransfer(5000, "LKR", "BOC", "1234567890", "REF12345");
        CreditCardPayment creditCard = new CreditCardPayment(20000, "USD", "4111111111111111", "John Doe", "12/27", 100000);
        DebitCardPayment debitCard = new DebitCardPayment(8000, "LKR", "5333333333333333", "Jane Smith", "09/26", 12000);

        List<Payment> payments = new ArrayList<>();
        payments.add(cod);
        payments.add(bankTransfer);
        payments.add(creditCard);
        payments.add(debitCard);

        for (Payment payment : payments) {
            payment.processPayment();
            payment.generateReceipt();
            System.out.println("Status: " + payment.getStatus());
            System.out.println("----------------------------");
        }
    }
}