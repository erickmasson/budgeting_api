package api.budgeting.domain;

import java.util.UUID;

public record AuditLogId(UUID uuid) {
   public AuditLogId(){
       this(UUID.randomUUID());
   }
}
