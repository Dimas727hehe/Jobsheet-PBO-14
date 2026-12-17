package id.ac.polinema.model;

/**
 * Satu booking antrean teller (data studi kasus Bank Mini).
 */
public class QueueBooking {
    private final String queueNumber;
    private final String owner;
    private final String account;
    private final String service;
    private final String priority;
    private final boolean smsNotification;
    private final String note;

    public QueueBooking(String queueNumber, String owner, String account, String service,
            String priority, boolean smsNotification, String note) {
        this.queueNumber = queueNumber;
        this.owner = owner;
        this.account = account;
        this.service = service;
        this.priority = priority;
        this.smsNotification = smsNotification;
        this.note = note;
    }

    public String getQueueNumber() {
        return queueNumber;
    }

    public String getOwner() {
        return owner;
    }

    public String getAccount() {
        return account;
    }

    public String getService() {
        return service;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isSmsNotification() {
        return smsNotification;
    }

    public String getNote() {
        return note;
    }
}
