package api.budgeting.infrastructure.persistence.repository;

import api.budgeting.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface AuditLogEntityRepository extends CrudRepository<AuditLogEntity, UUID> {
}
