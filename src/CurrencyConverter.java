import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double usdRate = 0.012;
        double eurRate = 0.011;
        double gbpRate = 0.0095;
        double jpyRate = 1.76;
        double aedRate = 0.044;
        double vndRate = 299.00;
        double idrRate = 190.00;

        System.out.println("Select conversion type:");
        System.out.println("1. INR → Other Currency");
        System.out.println("2. Other Currency → INR");
        System.out.print("Enter your choice: ");
        int type = sc.nextInt();

        System.out.println("\nAvailable Currencies:");
        System.out.println("1. USD (US Dollar)");
        System.out.println("2. EUR (Euro)");
        System.out.println("3. GBP (British Pound)");
        System.out.println("4. JPY (Japanese Yen)");
        System.out.println("5. AED (Dirham)");
        System.out.println("6. VND (Vietnamese Dong)");
        System.out.println("7. IDR (Indonesian Rupiah)");

        System.out.print("\nChoose currency number: ");
        int choice = sc.nextInt();

        double rate = 0;
        String currency = "";

        switch (choice) {
            case 1: rate = usdRate; currency = "USD"; break;
            case 2: rate = eurRate; currency = "EUR"; break;
            case 3: rate = gbpRate; currency = "GBP"; break;
            case 4: rate = jpyRate; currency = "JPY"; break;
            case 5: rate = aedRate; currency = "AED"; break;
            case 6: rate = vndRate; currency = "VND"; break;
            case 7: rate = idrRate; currency = "IDR"; break;
            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        double amount, converted;

        if (type == 1) {
            System.out.print("\nEnter amount in INR: ");
            amount = sc.nextDouble();
            converted = amount * rate;
            System.out.printf("\n%.2f INR = %.2f %s%n", amount, converted, currency);
        } else if (type == 2) {
            System.out.print("\nEnter amount in " + currency + ": ");
            amount = sc.nextDouble();
            converted = amount / rate;
            System.out.printf("\n%.2f %s = %.2f INR%n", amount, currency, converted);
        } else {
            System.out.println("Invalid conversion type!");
        }

        System.out.println("Conversion successful!");
    }
}
