// Okantey Naa Okailey 22488471 Question 4: Abstraction
public class SmsNotification extends Notification implements Schedulable {
    private static final int SMS_CHUNK_SIZE = 160;
    private static final double COST_PER_CHUNK = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int chunks = (length == 0) ? 1 : (int) Math.ceil(length / (double) SMS_CHUNK_SIZE);
        return chunks * COST_PER_CHUNK;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s -> %s", dateTime, getRecipient());
    }
}


