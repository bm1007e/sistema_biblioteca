package project.library.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Autor;
import project.library.entity.Genero;
import project.library.entity.Titulo;
import project.library.exception.EntidadNoEncontradaException;
import project.library.exception.datosEnviadosEnCuerpoNoExisten;
import project.library.mapper.TituloMapper;
import project.library.repository.AutorRepository;
import project.library.repository.GeneroRepository;
import project.library.repository.TituloRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class TituloServiceImpl implements TituloService {

    private final TituloMapper tituloMapper;
    private final TituloRepository tituloRepository;
    private final AutorRepository autorRepository;
    private final GeneroRepository generoRepository;


    @Transactional
    @Override
    public TituloResponse crearTitulo(TituloRequest tituloRequest) {
        List<Autor> listaAutores = autorRepository.findAllById(tituloRequest.autoresId());

        if (listaAutores.size() != tituloRequest.autoresId().size()) {

            String datosAutores = DevolverTextoIDs(tituloRequest.autoresId(),listaAutores,Autor::getId);
            throw new datosEnviadosEnCuerpoNoExisten(datosAutores,Autor.class,listaAutores.size());

        }

        List<Genero> listaGeneros = generoRepository.findAllById(tituloRequest.generosId());

        if (listaGeneros.size() != tituloRequest.generosId().size()) {

            String datosGeneros = DevolverTextoIDs(tituloRequest.generosId(),listaGeneros,Genero::getId);
            throw new datosEnviadosEnCuerpoNoExisten(datosGeneros, Genero.class, listaGeneros.size());
        }
        Set<Autor> autores = new HashSet<>(listaAutores);
        Set<Genero> generos = new HashSet<>(listaGeneros);

        Titulo tituloMapeado = tituloMapper.toEntity(tituloRequest.nombreTitulo(),autores,generos);
        Titulo tituloGuardado = tituloRepository.save(tituloMapeado);

        return tituloMapper.toResponse(tituloGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public TituloResponse findById(Long id) {

        Titulo tituloEncontrado = tituloRepository.findById(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("Titulo con id " + id + " no encontrado"));

        return tituloMapper.toResponse(tituloEncontrado);




    }

    private <T> String DevolverTextoIDs (Set<Long> datosID, List<T> listaEntidad, Function<T,Long> extractor) {

        Set<Long> idsEntidad = listaEntidad.stream()
                .map(extractor::apply)
                .collect(Collectors.toSet());

        Set<Long> idsNoExistentes = datosID.stream()
                .filter(ids -> !idsEntidad.contains(ids))
                .collect(Collectors.toSet());

        String textoIndicandoIDs = idsNoExistentes.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        return textoIndicandoIDs;
    }
}
