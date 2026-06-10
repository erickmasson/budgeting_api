package api.budgeting.application.output;

import api.budgeting.domain.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record TransactionOutPut(String id, String description, String category, double value) {
    public static TransactionOutPut from(Transaction transaction) {
        return new TransactionOutPut(
                transaction.getId().uuid().toString(),
                transaction.getDescription().toString(),
                transaction.getCategory().toString(),
                BigDecimal.valueOf(transaction.getAmount()).setScale(2, RoundingMode.HALF_UP).doubleValue());
    }
}
