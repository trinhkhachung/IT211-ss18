package com.re.session18.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ApiDataResponse <T>{
    private Boolean success;
    private String message;
    private T data;
    private Object error;
    private HttpStatus status;
}
