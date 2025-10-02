import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    // --- 1. Currency Rates (Simulated API Fetch) ---
    private static final Map<String, Double> EXCHANGE_RATES = new HashMap<>();

    static {
        // Rates are relative to a common base, let's assume USD
        EXCHANGE_RATES.put("USD", 1.0);
        EXCHANGE_RATES.put("EUR", 0.93); // 1 USD = 0.93 EUR
        EXCHANGE_RATES.put("GBP", 0.81); // 1 USD = 0.81 GBP
        EXCHANGE_RATES.put("JPY", 151.78); // 1 USD = 151.78 JPY
        EXCHANGE_RATES.put("INR", 83.30); // 1 USD = 83.30 INR
    }

    /**
     * Converts an amount from a base currency to a target currency.
     * @param amount The amount to convert.
     * @param baseCurrency The original currency (e.g., "USD").
     * @param targetCurrency The desired currency (e.g., "EUR").
     * @return The converted amount, or -1 if a currency is invalid.
     */
    public double convert(double amount, String baseCurrency, String targetCurrency) {
        // Normalize currency codes (case-insensitive check)
        String base = baseCurrency.toUpperCase();
        String target = targetCurrency.toUpperCase();

        if (!EXCHANGE_RATES.containsKey(base) || !EXCHANGE_RATES.containsKey(target)) {
            System.err.println("Error: Invalid currency code provided.");
            return -1; // Indicate failure
        }

        // --- 3. Currency Conversion ---
        // Step 1: Convert base amount to the common base (USD in this case)
        double amountInUSD = amount / EXCHANGE_RATES.get(base);

        // Step 2: Convert USD amount to the target currency
        return amountInUSD * EXCHANGE_RATES.get(target);
    }

    // --- Main method for demonstration ---
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        Scanner scanner = new Scanner(System.in);

        // --- 2. Amount Input & Currency Selection (Simplified Console UI) ---
        System.out.println("Available Currencies: USD, EUR, GBP, JPY, INR");

        System.out.print("Enter base currency (e.g., USD): ");
        String base = scanner.nextLine();

        System.out.print("Enter target currency (e.g., EUR): ");
        String target = scanner.nextLine();

        System.out.print("Enter amount to convert: ");
        double amount = scanner.nextDouble();

        double convertedAmount = converter.convert(amount, base, target);

        // --- 4. Display Result ---
        if (convertedAmount != -1) {
            String baseSymbol = getCurrencySymbol(base);
            String targetSymbol = getCurrencySymbol(target);

            System.out.println("\n--- Conversion Result ---");
            System.out.printf("%.2f %s (%s) is equal to %.2f %s (%s)\n",
                    amount, baseSymbol, base.toUpperCase(),
                    convertedAmount, targetSymbol, target.toUpperCase());
            System.out.println("-------------------------");
        }

        scanner.close();
    }

    /** Helper to get a simple currency symbol for display. */
    private static String getCurrencySymbol(String currencyCode) {
        return switch (currencyCode.toUpperCase()) {
            case "USD" -> "$";
            case "EUR" -> "€";
            case "GBP" -> "£";
            case "JPY" -> "¥";
            case "INR" -> "₹";
            default -> currencyCode.toUpperCase();
        };
    }
}
