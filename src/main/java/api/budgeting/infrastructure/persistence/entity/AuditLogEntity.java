package api.budgeting.infrastructure.persistence.entity;

import api.budgeting.domain.AuditLog;
import api.budgeting.domain.AuditLogId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
public class AuditLogEntity {
    @Id
    private UUID id;

    @Column(length = 1000)
    private String userCommand;

    @Column(length = 2000)
    private String aiResponse;

    private LocalDateTime timestamp;

    public AuditLogEntity(UUID id, String userCommand, String aiResponse, LocalDateTime timestamp) {
        this.id = id;
        this.userCommand = userCommand;
        this.aiResponse = aiResponse;
        this.timestamp = timestamp;
    }

    public static AuditLogEntity from(AuditLog domain){
        return new AuditLogEntity(
                domain.getId().uuid(),
                domain.getUserCommand(),
                domain.getAiResponse(),
                domain.getTimestamp()
        );
    }

    public AuditLog toDomain(){
        return new AuditLog(
                new AuditLogId(this.id),
                this.userCommand,
                this.aiResponse,
                this.timestamp
        );
    }
}
