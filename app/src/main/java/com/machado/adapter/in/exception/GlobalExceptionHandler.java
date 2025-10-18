package com.machado.adapter.in.exception;

import com.machado.adapter.in.exception.dto.InvalidParamExceptionDto;
import com.machado.adapter.in.exception.dto.NonExistingTableExceptionDto;
import com.machado.core.exception.DomainException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleDomainException(DomainException e) {
        return e.toProblemDetail();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {

        var fieldErrors = e.getFieldErrors()
                .stream()
                .map(f -> new InvalidParamExceptionDto(f.getField(), f.getDefaultMessage()))
                .toList();

        var pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        pd.setTitle("Field invalid");
        pd.setProperty("invalid-params", fieldErrors);

        return pd;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFoundException(ResourceNotFoundException e) {

        var fieldErrors = e.toString();

        var pd = ProblemDetail.forStatus(HttpStatus.EXPECTATION_FAILED);

        pd.setTitle("Field invalid");
        pd.setProperty("invalid-params", fieldErrors);

        return pd;
    }
}
