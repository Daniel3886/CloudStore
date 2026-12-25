package com.daniel.backend.sharing;

import lombok.Data;

@Data
class ShareFileRequestDto {
    private Long fileId;
    private String targetUserEmail;
    private String message;
}
