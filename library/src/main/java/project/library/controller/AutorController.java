package project.library.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.library.dto.AutorRequest;
import project.library.dto.AutorResponse;
import project.library.service.AutorService;


@RestController
@RequestMapping("/autores")
public class AutorController {

    private AutorService autorService;


    public AutorController (AutorService autorService) {
        this.autorService = autorService;

    }

    @GetMapping("{id}")
    public ResponseEntity<AutorResponse> obtenerAutor (@PathVariable Long id) {
        AutorResponse autorResponse = autorService.findById(id);
        return ResponseEntity.ok(autorResponse);

    }

    @PostMapping
    public ResponseEntity<AutorResponse> agregarAutor (AutorRequest autorRequest) {
        AutorResponse autorResponse = autorService.crear(autorRequest);
        return new ResponseEntity<>(autorResponse, HttpStatus.CREATED);

    }


}
