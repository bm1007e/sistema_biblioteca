package project.library.entity;

import jakarta.validation.constraints.NotBlank;

public class AutorRequest {

   @NotBlank
    private String nombre;
    @NotBlank
    private String paisDeNacimiento;
}
