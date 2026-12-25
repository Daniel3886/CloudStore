package com.daniel.backend.audit.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuditLogDto {
    private String action;
    private String performedBy;
    private String description;
    private LocalDateTime timestamp;
    private String fileDisplayName;
}
