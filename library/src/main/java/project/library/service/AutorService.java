package project.library.service;

import project.library.dto.AutorRequest;
import project.library.dto.AutorResponse;
import project.library.entity.Autor;

public interface AutorService {


     AutorResponse crear (AutorRequest autorRequest );
     AutorResponse findById (Long id);
}
