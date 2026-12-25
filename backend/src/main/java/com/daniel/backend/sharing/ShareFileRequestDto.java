package com.daniel.backend.sharing;

import lombok.Data;

@Data
public class ShareFileRequestDto {
    private Long fileId;
    private String targetUserEmail;
    private String message;
}
