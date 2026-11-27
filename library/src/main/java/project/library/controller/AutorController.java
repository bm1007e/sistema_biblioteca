package project.library.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import project.library.dto.AutorRequest;
import project.library.dto.AutorResponse;
import project.library.service.AutorService;

import java.net.URI;


@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;


    public AutorController (AutorService autorService) {
        this.autorService = autorService;

    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorResponse> obtenerAutor (@PathVariable Long id) {
        AutorResponse autorResponse = autorService.findById(id);
        return ResponseEntity.ok(autorResponse);

    }

    @PostMapping
    public ResponseEntity<AutorResponse> agregarAutor (@RequestBody @Valid AutorRequest autorRequest) {
        AutorResponse autorResponse = autorService.crear(autorRequest);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(autorResponse.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(autorResponse);

    }


}
