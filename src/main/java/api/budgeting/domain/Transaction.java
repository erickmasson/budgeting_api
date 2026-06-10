package api.budgeting.domain;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Transaction {

    private TransactionId id;
    private String description;
    private long amount;
    private Category category;

    public Transaction(TransactionId id, String description, long amount, Category category) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public Transaction(String description, long amount, Category category) {
        this.id = new TransactionId();
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public TransactionId getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public long getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }
}
