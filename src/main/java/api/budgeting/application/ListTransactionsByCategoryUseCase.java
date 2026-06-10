package api.budgeting.application;

import api.budgeting.application.output.TransactionOutPut;
import api.budgeting.domain.Category;
import api.budgeting.domain.TransactionRepository;
import api.budgeting.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTransactionsByCategoryUseCase {
    private final TransactionRepository transactionRepository;

    public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "list-transaction", description = "Lista transações financeiras por categoria")
    public List<TransactionOutPut> execute(@ToolParam(description = "Categoria de uma transação") Category category){
        return transactionRepository.findAllByCategory(category).stream().map(TransactionOutPut::from).toList();
    }
}
