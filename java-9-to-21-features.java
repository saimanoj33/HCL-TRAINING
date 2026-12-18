/**
 * Topic 15: Java 9–21 Key Features (Records, Sealed Types, Pattern Matching, Text Blocks, Switch).
 */
class Java9To21Features {
    // Sealed hierarchy (Java 17+)
    sealed interface Payment permits CardPayment, UpiPayment {}

    record CardPayment(String last4, double amount) implements Payment {}
    record UpiPayment(String upiId, double amount) implements Payment {}

    static String describePayment(Payment payment) {
        // Pattern matching in switch (Java 21+)
        return switch (payment) {
            case CardPayment(var last4, var amt) ->
                    String.format("Card ending %s paid %.2f", last4, amt);
            case UpiPayment(var id, var amt) ->
                    String.format("UPI (%s) paid %.2f", id, amt);
        };
    }

    public static void main(String[] args) {
        // Text block (Java 15+)
        String jsonSample = """
                {
                  "course": "Java Full Stack",
                  "ltsVersions": [8, 11, 17, 21]
                }
                """;
        System.out.println(jsonSample);

        Payment p1 = new CardPayment("4242", 2499.50);
        Payment p2 = new UpiPayment("user@upi", 850.00);

        System.out.println(describePayment(p1));
        System.out.println(describePayment(p2));
    }
}
