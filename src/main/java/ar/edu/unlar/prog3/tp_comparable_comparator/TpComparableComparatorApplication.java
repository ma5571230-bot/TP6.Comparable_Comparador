package ar.edu.unlar.prog3.tp_comparable_comparator; // Asegúrate de que esta línea coincida con tu archivo

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Le decimos a Spring que escanee el paquete global 'ar.edu.unlar.prog3' para que encuentre el controlador
@SpringBootApplication(scanBasePackages = "ar.edu.unlar.prog3")
public class TpComparableComparatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpComparableComparatorApplication.class, args);
    }

}
