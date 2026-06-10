package api.budgeting.infrastructure.persistence.repository;

import api.budgeting.domain.AuditLog;
import api.budgeting.domain.AuditLogRepository;
import api.budgeting.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.stereotype.Repository;

@Repository
public class JpaAuditLogRepository implements AuditLogRepository {

    private final AuditLogEntityRepository auditLogEntityRepository;

    public JpaAuditLogRepository(AuditLogEntityRepository auditLogEntityRepository) {
        this.auditLogEntityRepository = auditLogEntityRepository;
    }

    @Override
    public AuditLog save(AuditLog auditLog) {
        var entity = AuditLogEntity.from(auditLog);
        return auditLogEntityRepository.save(entity).toDomain();
    }
}
