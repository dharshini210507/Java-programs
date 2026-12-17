
import java.math.BigInteger;
public class Moneycalculator {
    static long toPaise(String rupees) {
        String[] parts = rupees.trim().split("\\.", -1);
        if (parts.length > 2 || parts[0].isEmpty()) {
            throw new IllegalArgumentException("Invalid amount");
        }
        BigInteger whole = new BigInteger(parts[0]);
        if (whole.signum() < 0) {
            throw new IllegalArgumentException("Negative amount");
        }
        String decimal = parts.length == 2 ? parts[1] : "";
        if (decimal.length() > 2 ||
            !decimal.matches("[0-9]*")) {
            throw new IllegalArgumentException("Invalid paise");
        }
        if (decimal.length() == 1) {
            decimal += "0";
        }
        if (decimal.isEmpty()) {
            decimal = "00";
        }
        BigInteger paise = whole.multiply(BigInteger.valueOf(100))
                .add(new BigInteger(decimal));
        return paise.longValueExact();
    }
    static long applyDiscount(long paise, int percent) {
        if (paise < 0 || percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid input");
        }
        BigInteger result = BigInteger.valueOf(paise)
                .multiply(BigInteger.valueOf(100 - percent))
                .add(BigInteger.valueOf(50))
                .divide(BigInteger.valueOf(100));

        return result.longValueExact();
    }
    static long addGst(long paise, int rate) {
        if (paise < 0 || rate < 0) {
            throw new IllegalArgumentException("Invalid input");
        }
        BigInteger result = BigInteger.valueOf(paise)
                .multiply(BigInteger.valueOf(100L + rate))
                .add(BigInteger.valueOf(50))
                .divide(BigInteger.valueOf(100));
        return result.longValueExact();
    }
    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, paise % 100);
    }
    public static void main(String[] args) {
        long a = toPaise("0.10");
        long b = toPaise("0.20");
        System.out.println("0.1 + 0.2 = " +
                format(a + b));
        long item1 = toPaise("100.00");
        long item2 = toPaise("199.99");
        long item3 = toPaise("50.00");
        long subtotal = item1 + item2 + item3;
        long discountedAmount = applyDiscount(subtotal, 12);
        long finalAmount = addGst(discountedAmount, 18);
        System.out.println("Subtotal: " + format(subtotal));
        System.out.println("After Discount: " +
                format(discountedAmount));
        System.out.println("Final Bill with GST: " +
                format(finalAmount));
    }
}
