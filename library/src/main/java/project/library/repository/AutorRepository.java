package project.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.library.entity.Autor;
import project.library.entity.Titulo;

import java.util.List;
import java.util.Optional;


public interface AutorRepository extends JpaRepository<Autor, Long>{

     Optional<Autor> findById(Long id);

}
