package project.library.exception;



import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(AutorNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> error404NotFound (AutorNoEncontradoException ex) {

        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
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

    @ExceptionHandler(NoexisteDato.class)
    public ResponseEntity<ErrorResponse> datosNoEncontrados (NoexisteDato ex) {

        ErrorResponse errorDatosNoEncontrados = new ErrorResponse(HttpStatus.UNPROCESSABLE_CONTENT.value()," los IDs que no encontraron fueron " + ex.getMessage(),LocalDateTime.now() );
        log.warn("datos no encontrados ");

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(errorDatosNoEncontrados);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejadorErrorGeneral (Exception ex) {
        ErrorResponse errorGeneral = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),"error interno, intente mas tarde",LocalDateTime.now());
        log.error("error preuba log : ",ex);


        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorGeneral);
    }
}
