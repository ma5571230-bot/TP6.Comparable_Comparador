package ar.edu.unlar.prog3.service;

import ar.edu.unlar.prog3.model.Estudiante;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EstudianteService {

    // Lista en memoria para guardar los 10 estudiantes
    private final List<Estudiante> estudiantes = new ArrayList<>();
    
    // Mapa de estrategias de ordenamiento (Patrón Strategy)
    private final Map<String, Comparator<Estudiante>> estrategias = new HashMap<>();

    /**
     * Inicializa los datos de prueba y define las estrategias de ordenamiento.
     */
    @PostConstruct
    public void init() {
        // 1. Cargamos los 10 estudiantes sugeridos por la cátedra (Punto 5.2)
        estudiantes.add(new Estudiante("LU-2024-001", "Martín Quiroga", 8.5, 22, 18));
        estudiantes.add(new Estudiante("LU-2024-002", "Valeria Díaz", 8.5, 20, 15));
        estudiantes.add(new Estudiante("LU-2024-003", "Facundo Castro", 7.2, 24, 22));
        estudiantes.add(new Estudiante("LU-2024-004", "Camila Torres", 9.1, 21, 24));
        estudiantes.add(new Estudiante("LU-2024-005", "Lucas González", 9.1, 23, 24));
        estudiantes.add(new Estudiante("LU-2024-006", "Agustina López", 6.8, 19, 10));
        estudiantes.add(new Estudiante("LU-2024-007", "Nahuel Herrera", 7.5, 22, 14));
        estudiantes.add(new Estudiante("LU-2024-008", "Florencia Ríos", 8.9, 25, 20));
        estudiantes.add(new Estudiante("LU-2024-009", "Tomás Sosa", 6.5, 20, 12));
        estudiantes.add(new Estudiante("LU-2024-010", "Lucía Fernández", 7.8, 21, 16));

        // 2. Definimos los comparadores usando Method References (Punto 4 y 8)
        // Usamos .thenComparing para resolver empates por Legajo de forma predecible (Punto 7)
        estrategias.put("legajo", Comparator.comparing(Estudiante::getLegajo));
        estrategias.put("nombre", Comparator.comparing(Estudiante::getNombre).thenComparing(Estudiante::getLegajo));
        estrategias.put("edad", Comparator.comparing(Estudiante::getEdad).thenComparing(Estudiante::getLegajo));
        estrategias.put("promedio", Comparator.comparing(Estudiante::getPromedio).thenComparing(Estudiante::getLegajo));
        estrategias.put("materiasAprobadas", Comparator.comparing(Estudiante::getCantidadMateriasAprobadas).thenComparing(Estudiante::getLegajo));
    }

    /**
     * Ordena y devuelve la lista de estudiantes según el criterio y orden indicado.
     */
    public List<Estudiante> ordenar(String sortBy, String order) {
        // Buscamos la estrategia en el mapa
        Comparator<Estudiante> comparator = estrategias.get(sortBy);

        // Si el criterio no existe, lanzamos una excepción (Punto 8)
        if (comparator == null) {
            throw new IllegalArgumentException(sortBy);
        }

        // Si piden orden descendente, invertimos el comparador usando .reversed() (Punto 5 y 8)
        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        // Creamos una copia de la lista original para no desordenar los datos base
        List<Estudiante> listaOrdenada = new ArrayList<>(estudiantes);
        listaOrdenada.sort(comparator);

        return listaOrdenada;
    }
    
    public List<String> getCriteriosAceptados() {
        return new ArrayList<>(estrategias.keySet());
    }
}