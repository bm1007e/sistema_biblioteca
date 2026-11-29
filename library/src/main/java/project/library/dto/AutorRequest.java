package project.library.dto;


import jakarta.validation.constraints.NotBlank;

public record AutorRequest (@NotBlank (message = "escriba un nombre valido") String nombre, @NotBlank (message = "escriba un pais valido") String paisDeNacimiento ) {

}
