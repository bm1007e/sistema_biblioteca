package project.library.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "autor")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @NotBlank (message = "escriba un nombre valido1")
    private String nombre;
    @NotBlank (message = "escriba un pais valido1")
    private String paisDeNacimiento;
}
