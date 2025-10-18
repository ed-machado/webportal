package com.machado.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class UrlAlreadyShortenedException extends DomainException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pd = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);

        pd.setTitle("This URL was already shortened.");
        pd.setDetail("Already shortened this URL.");

        return pd;
    }
}
