package Mascotas.GestionMascota.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name= "Mascotas")
@ToString
public class Mascota {
    @Id
    private Long id;
    private String nombre;
    private Integer edad;
    private String dueño;



}