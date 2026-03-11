package forohub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Importante

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		// ESTA LÍNEA ES SOLO PARA LA PRUEBA:
		System.out.println("HASH GENERADO POR MI SISTEMA: " + new BCryptPasswordEncoder().encode("123456"));

		SpringApplication.run(Application.class, args);
	}
}
