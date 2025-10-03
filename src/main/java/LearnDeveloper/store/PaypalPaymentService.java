package LearnDeveloper.store;

public class PaypalPaymentService implements PaymentService {
    public void processPayment(double amount){
        System.out.println("Processing payment of $" + amount + " through PayPal.");
    }
}
