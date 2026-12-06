package project.library.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Titulo;
import project.library.service.TituloService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/titulos")
public class TituloController {

    private final TituloService tituloService;


    @PostMapping
    public ResponseEntity<TituloResponse> crearTitulo (@Valid @RequestBody TituloRequest tituloRequest) {
        TituloResponse tituloResponse = tituloService.crearTitulo(tituloRequest);


        return ResponseEntity.status(HttpStatus.CREATED).body(tituloResponse);


    }
}
