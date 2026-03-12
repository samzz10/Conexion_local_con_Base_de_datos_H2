package Mascotas.GestionMascota.repositorio;

import Mascotas.GestionMascota.entidades.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioMascota extends JpaRepository<Mascota, Long> {
}
