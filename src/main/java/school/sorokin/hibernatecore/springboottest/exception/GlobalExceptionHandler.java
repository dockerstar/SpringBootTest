package school.sorokin.hibernatecore.springboottest.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import school.sorokin.hibernatecore.springboottest.dto.ServerErrorDTO;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ServerErrorDTO> handleResourceNotFoundException(ResourceNotFoundException e) {
        log.info("Ресурс не был найден ", e);

        ServerErrorDTO serverErrorDTO = new ServerErrorDTO(
                "Ресурс не был найден",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(serverErrorDTO);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ServerErrorDTO> handleConflictException(ConflictException e) {
        log.info("Got conflict exception ", e);

        ServerErrorDTO serverErrorDTO = new ServerErrorDTO(
                "Got conflict exception",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(serverErrorDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServerErrorDTO> handleValidationException(MethodArgumentNotValidException e) {
        log.info("Got validation exception ", e);

        String detailedError = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ServerErrorDTO serverErrorDTO = new ServerErrorDTO(
                "Ошибка валидации в запросе",
                detailedError,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(serverErrorDTO);
    }

    @ExceptionHandler
    public ResponseEntity<ServerErrorDTO> handleGenericException(Exception e) {
        log.info("Server error ", e);

        ServerErrorDTO serverErrorDTO = new ServerErrorDTO(
                "Server error",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(serverErrorDTO);
    }
}
