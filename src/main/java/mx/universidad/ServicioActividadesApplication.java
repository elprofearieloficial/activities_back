package mx.universidad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
		"mx.universidad.actividades",
		"mx.universidad.profesores"
})
public class ServicioActividadesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServicioActividadesApplication.class, args);
	}

}
