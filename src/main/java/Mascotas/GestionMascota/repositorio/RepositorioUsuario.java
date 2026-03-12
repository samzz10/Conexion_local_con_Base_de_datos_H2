package Mascotas.GestionMascota.repositorio;

import Mascotas.GestionMascota.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
}
