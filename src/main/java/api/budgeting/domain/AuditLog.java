package api.budgeting.domain;

import java.time.LocalDateTime;

public class AuditLog {
    private AuditLogId id;
    private String userCommand;
    private String aiResponse;
    private LocalDateTime timestamp;

    public AuditLog(AuditLogId id, String userCommand, String aiResponse, LocalDateTime timestamp) {
        this.id = id;
        this.userCommand = userCommand;
        this.aiResponse = aiResponse;
        this.timestamp = timestamp;
    }

    public AuditLog(String userCommand, String aiResponse) {
        this.id = new AuditLogId();
        this.userCommand = userCommand;
        this.aiResponse = aiResponse;
        this.timestamp = LocalDateTime.now();
    }

    public AuditLogId getId() {
        return id;
    }

    public String getUserCommand() {
        return userCommand;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
