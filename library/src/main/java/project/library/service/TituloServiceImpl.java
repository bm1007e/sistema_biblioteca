package project.library.service;


import io.micrometer.observation.Observation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Autor;
import project.library.entity.Titulo;
import project.library.exception.AutorNoEncontradoException;
import project.library.exception.GlobalExceptionHandler;
import project.library.exception.NoexisteDato;
import project.library.mapper.TituloMapper;
import project.library.repository.AutorRepository;
import project.library.repository.TituloRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class TituloServiceImpl implements TituloService {

    private final TituloMapper tituloMapper;
    private final TituloRepository tituloRepository;
    private final AutorRepository autorRepository;


    @Transactional
    @Override
    public TituloResponse crearTitulo(TituloRequest tituloRequest) {
        List<Autor> ListaAutores = autorRepository.findAllById(tituloRequest.autoresId());

        if (ListaAutores.size() != tituloRequest.autoresId().size()) {

            String datos = convertirListASetyDevolverTextoIDsNoEncontrados(tituloRequest.autoresId(),ListaAutores);
            throw new NoexisteDato(datos);

        }
        Set<Autor> autores = new HashSet<>(ListaAutores);
        /// Set<Genero> generos = (Set<Genero>) autorRepository.findAllById(tituloRequest.generoId()); </Genero>
        Titulo tituloMapeado = tituloMapper.toEntity(tituloRequest.nombreTitulo(),autores);
        Titulo tituloGuardado = tituloRepository.save(tituloMapeado);
        return tituloMapper.toResponse(tituloGuardado);
    }

    @Override
    public TituloResponse findById(Long id) {
        return null;
    }



    private String convertirListASetyDevolverTextoIDsNoEncontrados (Set<Long> autoresID, List<Autor> listaAutores) {

        Set<Long> idAutores = listaAutores.stream()
                .map(Autor::getId)
                .collect(Collectors.toSet());

        Set<Long> idsNoExistentes = autoresID.stream()
                .filter(m -> !idAutores.contains(m))
                .collect(Collectors.toSet());

        String textoIndicandoIDs = idsNoExistentes.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        return textoIndicandoIDs;
    }
}
