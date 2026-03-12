package Mascotas.GestionMascota;

import Mascotas.GestionMascota.entidades.Mascota;

import Mascotas.GestionMascota.servicios.ServicioMascota;
import com.sun.jdi.connect.Connector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionMascotaApplication {
	@Autowired
	ServicioMascota servicioMascota;

	public static void main(String[] args) {
		SpringApplication.run(GestionMascotaApplication.class, args);
	}
    @Bean
	public CommandLineRunner commandLineRunner(ApplicationArguments ctx){
		return args ->{
			System.out.println("iniciando");
			Mascota mascota = new Mascota();
			mascota.setEdad(12);
			mascota.setNombre("Maxstill");
			mascota.setId(11123336L);
			mascota.setDueño("Samuel Neira rojas");
			Mascota mascotacreada= servicioMascota.crea(mascota);
			System.out.println(mascotacreada);

		};

	}

}
