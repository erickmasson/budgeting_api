package api.budgeting.application;

import api.budgeting.domain.AuditLog;
import api.budgeting.domain.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateAuditLogUseCase {
    private final AuditLogRepository auditLogRepository;

    public CreateAuditLogUseCase(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void execute(String command, String aiResponse){
        var log = new AuditLog(command, aiResponse);
        auditLogRepository.save(log);
    }
}
