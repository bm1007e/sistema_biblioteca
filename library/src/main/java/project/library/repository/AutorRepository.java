package project.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.library.entity.Autor;

import java.util.Optional;


public interface AutorRepository extends JpaRepository<Autor, Long>{

     Optional<Autor> findById(Long id);

}
