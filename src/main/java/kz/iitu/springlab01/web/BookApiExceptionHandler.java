package kz.iitu.springlab01.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = BookApiController.class)
public class BookApiExceptionHandler {

    @ExceptionHandler(BookApiController.BookNotFoundException.class)
    public ProblemDetail notFound(BookApiController.BookNotFoundException error) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, error.getMessage());
    }
}
