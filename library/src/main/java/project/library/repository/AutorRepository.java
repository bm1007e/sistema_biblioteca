package project.library.repository;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import project.library.entity.Autor;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long>{



}
