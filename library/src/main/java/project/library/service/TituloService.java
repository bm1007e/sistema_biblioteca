package project.library.service;

import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;

public interface TituloService {

    TituloResponse crearTitulo (TituloRequest tituloRequest);
    TituloResponse findById( Long id);
}
