package com.daniel.backend.audit;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
class AuditLogDto {
    private String action;
    private String performedBy;
    private String description;
    private LocalDateTime timestamp;
    private String fileDisplayName;
}
