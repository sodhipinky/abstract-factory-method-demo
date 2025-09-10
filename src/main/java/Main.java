import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Select a payment method: (ApplePay, Stripe, PayPal)");
        String paymentMethod = input.nextLine();

        System.out.println("Enter payment amount:");
        double amount = input.nextDouble();

        switch (paymentMethod) {
            case "ApplePay":
                ApplePay applePay = new ApplePay();
                applePay.processPayment(amount);
                break;
            case "Stripe":
                Stripe stripe = new Stripe();
                stripe.processPayment(amount);
                break;
            case "PayPal":
                PayPal payPal = new PayPal();
                payPal.processPayment(amount);
                break;
            default:
                System.out.println("Invalid payment method selected.");
        }
    }
}
