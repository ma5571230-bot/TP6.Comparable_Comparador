package ar.edu.unlar.prog3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ar.edu.unlar.prog3.model.Estudiante;
import ar.edu.unlar.prog3.service.EstudianteService;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    // Inyección por constructor (Buenas prácticas de diseño)
    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    /**
     * Endpoint para obtener los estudiantes ordenados dinámicamente.
     * Ejemplo: GET /api/estudiantes?sortBy=promedio&order=asc
     */
    @GetMapping
    public List<Estudiante> getEstudiantesOrdenados(
            @RequestParam(defaultValue = "promedio") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        // Delegamos puramente la lógica de ordenamiento al servicio (Punto 8)
        return estudianteService.ordenar(sortBy, order);
    }
}
