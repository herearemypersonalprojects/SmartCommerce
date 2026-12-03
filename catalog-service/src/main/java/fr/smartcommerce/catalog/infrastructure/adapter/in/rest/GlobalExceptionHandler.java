package fr.smartcommerce.catalog.infrastructure.adapter.in.rest;

import fr.smartcommerce.catalog.domain.exception.DuplicateSkuException;
import fr.smartcommerce.catalog.domain.exception.InvalidProductException;
import fr.smartcommerce.catalog.domain.exception.ProductNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ProblemDetail handleProductNotFound(
            ProductNotFoundException exception
    ) {

        return createProblem(
                HttpStatus.NOT_FOUND,
                "Product not found",
                exception.getMessage()
        );
    }

    @ExceptionHandler(DuplicateSkuException.class)
    public ProblemDetail handleDuplicateSku(
            DuplicateSkuException exception
    ) {

        return createProblem(
                HttpStatus.CONFLICT,
                "Duplicate SKU",
                exception.getMessage()
        );
    }

    @ExceptionHandler(InvalidProductException.class)
    public ProblemDetail handleInvalidProduct(
            InvalidProductException exception
    ) {

        return createProblem(
                HttpStatus.BAD_REQUEST,
                "Invalid product",
                exception.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(
            MethodArgumentNotValidException exception
    ) {

        Map<String, String> errors = new LinkedHashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.putIfAbsent(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                "Validation failed",
                "One or more request fields are invalid"
        );

        problem.setProperty("errors", errors);

        return problem;
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail handleTypeMismatch(
            MethodArgumentTypeMismatchException exception
    ) {

        return createProblem(
                HttpStatus.BAD_REQUEST,
                "Invalid parameter",
                "Invalid value for parameter: "
                        + exception.getName()
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleUnreadableMessage(
            HttpMessageNotReadableException exception
    ) {

        return createProblem(
                HttpStatus.BAD_REQUEST,
                "Invalid request body",
                "The request body is missing or malformed"
        );
    }

    private ProblemDetail createProblem(
            HttpStatus status,
            String title,
            String detail
    ) {

        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(
                        status,
                        detail
                );

        problem.setTitle(title);

        return problem;
    }
}