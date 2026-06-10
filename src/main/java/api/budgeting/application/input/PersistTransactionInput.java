package api.budgeting.application.input;

import api.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto") String description,
        @ToolParam(description = "Valor do gasto") long amount,
        @ToolParam(description = "Categoria da transação") Category category) {
}
