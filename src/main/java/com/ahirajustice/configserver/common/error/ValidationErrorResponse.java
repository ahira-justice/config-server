package com.ahirajustice.configserver.common.error;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class ValidationErrorResponse extends ErrorResponse {
    
    private Map<String, String> errors;

    public ValidationErrorResponse() {
        super();
    }

}
