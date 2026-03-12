package Mascotas.GestionMascota.servicios;

import Mascotas.GestionMascota.entidades.Mascota;
import Mascotas.GestionMascota.repositorio.RepositorioMascota;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ServicioMascota {
    @Autowired
    RepositorioMascota repositorioMascota;

    public Mascota crea(Mascota mascota){return this.repositorioMascota.save(mascota);}

}
