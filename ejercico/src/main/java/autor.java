package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "autores")
@Getter
@Setter
@NamedQueries({
        @NamedQuery(
                name = "Autor.findAll",
                query = "SELECT a FROM Autor a"
        )
})
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_autor", length = 60, nullable = false)
    private String nombre;

    @Column(name = "nacionalidad", length = 60, nullable = false)
    private String nacionalidad;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNac;

    public Autor() {
    }

    public Autor(String nombre, String nacionalidad, LocalDate fechaNac) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNac = fechaNac;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", fechaNac=" + fechaNac +
                '}';
    }
}

