package project.library.exception;



import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(EntidadNoEncontradaException.class)
    public ResponseEntity<ErrorResponse> error404NotFound (EntidadNoEncontradaException ex) {

        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(error.status()).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> argumentoNoValido (MethodArgumentNotValidException ex) {

        List<FieldError> exceptionDetalles = ex.getBindingResult().getFieldErrors();

        String texto = exceptionDetalles.stream()
                .map(n -> n.getField() + " : " + n.getDefaultMessage())
                .collect(Collectors.joining(", "));


        ErrorResponse respuestaError = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),texto,LocalDateTime.now());


        return ResponseEntity.status(respuestaError.status()).body(respuestaError);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> argumentoInvalido (MethodArgumentTypeMismatchException ex) {
        assert ex.getRequiredType() != null;
        String mensajeError = "el " + ex.getName() + " que escribio no es el esperado, debe escribir un " + ex.getRequiredType().descriptorString();

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), mensajeError ,LocalDateTime.now());

        return ResponseEntity.status(errorResponse.status()).body(errorResponse);

    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> datoNoValido (ConstraintViolationException ex) {


        String mensaje = ex.getConstraintViolations().stream()
                .map(item -> item.getMessage() + " revisa este valor enviado" + Objects.requireNonNullElse(item.getInvalidValue(),"nulo/vacio"))
                .collect(Collectors.joining(", "));


        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), mensaje ,LocalDateTime.now());

        return ResponseEntity.unprocessableContent().body(errorResponse);

    }



    @ExceptionHandler(datosEnviadosEnCuerpoNoExisten.class)
    public ResponseEntity<ErrorResponse> datosEnviadosEnCuerpoNoExisten (datosEnviadosEnCuerpoNoExisten ex) {

        ErrorResponse errorDatosNoEncontrados = new ErrorResponse(HttpStatus.UNPROCESSABLE_CONTENT.value(), ex.getMessage(),LocalDateTime.now() );
        log.warn("datos no encontrados {}", ex.getMessage());

        return ResponseEntity.unprocessableContent().body(errorDatosNoEncontrados);
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> jsonRoto (HttpMessageNotReadableException ex) {

        ErrorResponse errorJsonRoto = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage(),LocalDateTime.now());

        return ResponseEntity.badRequest().body(errorJsonRoto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejadorErrorGeneral (Exception ex) {
        ErrorResponse errorGeneral = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),"error interno, intente mas tarde",LocalDateTime.now());
        log.error("error interno de servidor u programa en : ",ex);


        return ResponseEntity.internalServerError().body(errorGeneral);
    }
}
