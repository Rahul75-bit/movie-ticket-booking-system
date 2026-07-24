package com.rahul.response_wrapper;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {

    private boolean success = false;

    private String message;

    private int status;

//    to handle field-validation errors
    private Map<String, String> fieldErrors;
}
