package com.user.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ValidateTokenResponse {
    private Boolean active;
}
