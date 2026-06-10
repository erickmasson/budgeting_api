package api.budgeting.infrastructure.http.request;

import api.budgeting.application.input.PersistTransactionInput;
import api.budgeting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
