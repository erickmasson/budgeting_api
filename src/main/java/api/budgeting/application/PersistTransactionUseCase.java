package api.budgeting.application;

import api.budgeting.application.input.PersistTransactionInput;
import api.budgeting.application.output.TransactionOutPut;
import api.budgeting.domain.Transaction;
import api.budgeting.domain.TransactionId;
import api.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutPut execute(PersistTransactionInput input){
        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));


        return TransactionOutPut.from(transaction);
    }
}
