package ar.edu.unlar.prog3.excepcion;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import ar.edu.unlar.prog3.service.EstudianteService;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final EstudianteService estudianteService;

    public GlobalExceptionHandler(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    /**
     * Captura las excepciones de argumentos inválidos y devuelve un formato JSON estructurado.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidSortBy(IllegalArgumentException ex) {
        Map<String, Object> body = new HashMap<>();
        
        body.put("error", "Criterio de ordenamiento no válido");
        body.put("criterioRecibido", ex.getMessage());
        body.put("criteriosAceptados", estudianteService.getCriteriosAceptados());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}