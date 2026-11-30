
public class ExternalPayPalLib {

    public double makeTransaction(double value, String currency) {

        System.out.println("Processing PayPal transaction...");
        System.out.println("Currency: " + currency);
        System.out.println("Value: " + value);

        System.out.println("PayPal transaction successful");

        return value;
    }
}
