package cl.citamedica.sophic_cita_medica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SophicCitaMedicaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SophicCitaMedicaApplication.class, args);
	}

}
