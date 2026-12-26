package project.library.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.library.dto.AutorRequest;
import project.library.dto.AutorResponse;
import project.library.entity.Autor;
import project.library.exception.EntidadNoEncontradaException;
import project.library.mapper.AutorMapper;
import project.library.repository.AutorRepository;

import java.util.List;


@Service
public class AutorServiceImpl implements AutorService{

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public AutorServiceImpl (AutorRepository autorRepository, AutorMapper autorMapper) {
        this.autorRepository = autorRepository;
        this.autorMapper = autorMapper;
    }

@Transactional (rollbackFor = Exception.class)
    @Override
    public AutorResponse crear(AutorRequest autorRequest) {
        Autor autoraGuardar = autorMapper.toEntity(autorRequest);
        Autor autorCreado = autorRepository.save(autoraGuardar);
        return autorMapper.toResponse(autorCreado);
    }

    @Transactional (readOnly = true)
    @Override
    public AutorResponse findById(Long id) {
        Autor buscarRepository = autorRepository.findById(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("autor con id " + id + " no encontrado" ));

        AutorResponse response = autorMapper.toResponse(buscarRepository);


        return response;
    }



}
