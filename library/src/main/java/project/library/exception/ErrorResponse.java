package project.library.exception;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public record ErrorResponse( int status, String mensaje, LocalDateTime fecha) {
}
