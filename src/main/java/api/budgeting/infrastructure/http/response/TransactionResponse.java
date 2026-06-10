package api.budgeting.infrastructure.http.response;

import api.budgeting.application.output.TransactionOutPut;

public record TransactionResponse(String id, String category, String description, double amount) {
    public static TransactionResponse from(TransactionOutPut output) {
        return new TransactionResponse(output.id(), output.category(), output.description(), output.value());
    }
}
