package api.budgeting.domain;

public interface AuditLogRepository {
    AuditLog save(AuditLog auditLog);
}
