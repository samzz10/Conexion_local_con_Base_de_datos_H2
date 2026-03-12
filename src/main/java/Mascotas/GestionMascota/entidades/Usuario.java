package Mascotas.GestionMascota.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name= "Usuarios")
@ToString
public class Usuario {
    @Id
    private Long id;
    private String nombre;
    private String apellido;
    private Integer edad;
}
