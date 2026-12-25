package com.daniel.backend.sharing.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SharedFileDto {
    private Long permissionId;
    private Long fileId;
    private String displayName;
    private String sharedBy;
    private String s3Key;
    private String message;
    private LocalDateTime sharedAt;
    private ShareStatus shareStatus;
    private LocalDateTime shareStatusChangedAt;
}
