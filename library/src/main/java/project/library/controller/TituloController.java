package project.library.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Titulo;
import project.library.service.TituloService;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("/titulos")
@Validated
public class TituloController {

    private final TituloService tituloService;


    @PostMapping
    public ResponseEntity<TituloResponse> crearTitulo (@Valid @RequestBody TituloRequest tituloRequest) {
        TituloResponse tituloResponse = tituloService.crearTitulo(tituloRequest);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(tituloResponse.id())
                .toUri();

        return ResponseEntity.created(ubicacion).body(tituloResponse);


    }

    @GetMapping("/{id}")
    public ResponseEntity<TituloResponse> buscarUnTitulo ( @Positive(message = "el id debe ser mayor a 0") @PathVariable Long id) {

        TituloResponse tituloResponse = tituloService.findById(id);

        return ResponseEntity.ok().body(tituloResponse);
    }





}
